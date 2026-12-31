package com.w2182029.support_desk.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.w2182029.support_desk.exception.BadRequestException;
import com.w2182029.support_desk.exception.ConflictException;
import com.w2182029.support_desk.exception.NotFoundException;
import com.w2182029.support_desk.model.Agent;
import com.w2182029.support_desk.model.Priority;
import com.w2182029.support_desk.model.RequestStatus;
import com.w2182029.support_desk.model.SupportRequest;
import com.w2182029.support_desk.repository.SupportRequestRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class SupportRequestService {

	private final SupportRequestRepository requestRepository;
	private final CustomerService customerService;
	private final AgentService agentService;
	private final int criticalHours;
	private final int highHours;
	private final int mediumHours;
	private final int lowHours;

	public SupportRequestService(SupportRequestRepository requestRepository,
			CustomerService customerService,
			AgentService agentService,
			@Value("${sla.hours.critical}") int criticalHours,
			@Value("${sla.hours.high}") int highHours,
			@Value("${sla.hours.medium}") int mediumHours,
			@Value("${sla.hours.low}") int lowHours) {
		this.requestRepository = requestRepository;
		this.customerService = customerService;
		this.agentService = agentService;
		this.criticalHours = criticalHours;
		this.highHours = highHours;
		this.mediumHours = mediumHours;
		this.lowHours = lowHours;

		// The example requests are loaded without a deadline, so set them here
		requestRepository.findAll()
				.forEach(request -> request.setDeadline(calculateDeadline(request)));
	}

	public SupportRequest findById(Long id) {
		return requestRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("Request " + id + " not found"));
	}

	// A filter that is null is ignored, so search(null, null) returns every request
	public List<SupportRequest> search(RequestStatus status, Priority priority) {
		return requestRepository.findAll().stream()
				.filter(request -> status == null || request.getStatus() == status)
				.filter(request -> priority == null || request.getPriority() == priority)
				.toList();
	}

	public Map<RequestStatus, Long> countByStatus() {
		return requestRepository.findAll().stream()
				.collect(Collectors.groupingBy(SupportRequest::getStatus, Collectors.counting()));
	}

	public SupportRequest create(SupportRequest request) {
		validate(request.getTitle(), request.getPriority());
		customerService.findById(request.getCustomerId());
		request.setId(null);
		request.setDeadline(calculateDeadline(request));
		return requestRepository.save(request);
	}

	public SupportRequest update(Long id, String title, String description, Priority priority) {
		SupportRequest request = findById(id);
		checkNotClosed(request);
		validate(title, priority);
		request.setTitle(title);
		request.setDescription(description);
		request.setPriority(priority);
		request.setDeadline(calculateDeadline(request));
		return requestRepository.save(request);
	}

	public SupportRequest assign(Long requestId, Long agentId) {
		SupportRequest request = findById(requestId);
		checkNotClosed(request);
		Agent agent = agentService.findById(agentId);
		if (!agent.isAvailable()) {
			throw new ConflictException("Agent " + agentId + " is not available");
		}
		request.setAgentId(agentId);
		request.setStatus(RequestStatus.ASSIGNED);
		return requestRepository.save(request);
	}

	public SupportRequest close(Long id) {
		SupportRequest request = findById(id);
		checkNotClosed(request);
		request.setStatus(RequestStatus.CLOSED);
		return requestRepository.save(request);
	}

	public void delete(Long id) {
		findById(id);
		requestRepository.deleteById(id);
	}

	private LocalDateTime calculateDeadline(SupportRequest request) {
		int hours = priorityHours(request.getPriority()) + request.extraHours();
		return request.getCreatedAt().plusHours(hours);
	}

	private int priorityHours(Priority priority) {
		return switch (priority) {
			case CRITICAL -> criticalHours;
			case HIGH -> highHours;
			case MEDIUM -> mediumHours;
			case LOW -> lowHours;
		};
	}

	private void checkNotClosed(SupportRequest request) {
		if (request.getStatus() == RequestStatus.CLOSED) {
			throw new ConflictException("Request " + request.getId() + " is closed and cannot be changed");
		}
	}

	private void validate(String title, Priority priority) {
		if (title == null || title.isBlank()) {
			throw new BadRequestException("Request title must not be empty");
		}
		if (priority == null) {
			throw new BadRequestException("Request priority is required");
		}
	}

}
