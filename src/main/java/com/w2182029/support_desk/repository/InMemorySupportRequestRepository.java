package com.w2182029.support_desk.repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.w2182029.support_desk.model.ChangeRequest;
import com.w2182029.support_desk.model.Incident;
import com.w2182029.support_desk.model.Priority;
import com.w2182029.support_desk.model.RequestStatus;
import com.w2182029.support_desk.model.ServiceRequest;
import com.w2182029.support_desk.model.SupportRequest;
import org.springframework.stereotype.Repository;

@Repository
public class InMemorySupportRequestRepository implements SupportRequestRepository {

	private final Map<Long, SupportRequest> requests = new HashMap<>();
	private long nextId = 1;

	public InMemorySupportRequestRepository() {
		LocalDateTime now = LocalDateTime.now();
		save(new Incident(null, "Laptop won't start", "Black screen when switched on",
				Priority.HIGH, 1L, now));
		save(new Incident(null, "Email server down", "Nobody can send or receive email",
				Priority.CRITICAL, 2L, now.minusHours(10)));
		save(new ServiceRequest(null, "Install IntelliJ", "Needed for a new project",
				Priority.LOW, 3L, now));
		save(new ChangeRequest(null, "Upgrade office Wi-Fi", "Replace the old routers",
				Priority.MEDIUM, 4L, now));

		SupportRequest closed = new ServiceRequest(null, "Reset password", "Locked out of account",
				Priority.MEDIUM, 5L, now.minusDays(2));
		closed.setAgentId(1L);
		closed.setStatus(RequestStatus.CLOSED);
		save(closed);
	}

	@Override
	public List<SupportRequest> findAll() {
		return new ArrayList<>(requests.values());
	}

	@Override
	public Optional<SupportRequest> findById(Long id) {
		return Optional.ofNullable(requests.get(id));
	}

	@Override
	public SupportRequest save(SupportRequest request) {
		if (request.getId() == null) {
			request.setId(nextId);
			nextId++;
		}
		requests.put(request.getId(), request);
		return request;
	}

	@Override
	public void deleteById(Long id) {
		requests.remove(id);
	}

}
