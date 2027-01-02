package com.w2182029.support_desk.service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

import com.w2182029.support_desk.dto.OverdueRequest;
import com.w2182029.support_desk.model.RequestStatus;
import com.w2182029.support_desk.model.SupportRequest;
import org.springframework.stereotype.Service;

@Service
public class OverdueService {

	private final SupportRequestService requestService;

	public OverdueService(SupportRequestService requestService) {
		this.requestService = requestService;
	}

	// The request that is the most overdue comes first
	public List<OverdueRequest> findOverdue() {
		LocalDateTime now = LocalDateTime.now();
		return requestService.search(null, null).stream()
				.filter(request -> request.getStatus() != RequestStatus.CLOSED)
				.filter(request -> request.getDeadline().isBefore(now))
				.sorted(Comparator.comparing(SupportRequest::getDeadline))
				.map(request -> toOverdueRequest(request, now))
				.toList();
	}

	private OverdueRequest toOverdueRequest(SupportRequest request, LocalDateTime now) {
		long hoursOverdue = Duration.between(request.getDeadline(), now).toHours();
		return new OverdueRequest(request.getId(), request.getTitle(), request.getPriority(),
				request.getAgentId(), request.getDeadline(), hoursOverdue);
	}

}
