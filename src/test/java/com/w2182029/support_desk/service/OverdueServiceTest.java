package com.w2182029.support_desk.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.List;

import com.w2182029.support_desk.dto.OverdueRequest;
import com.w2182029.support_desk.model.Incident;
import com.w2182029.support_desk.model.Priority;
import com.w2182029.support_desk.model.RequestStatus;
import com.w2182029.support_desk.model.SupportRequest;
import org.junit.jupiter.api.Test;

class OverdueServiceTest {

	private final SupportRequestService requestService = mock(SupportRequestService.class);
	private final OverdueService overdueService = new OverdueService(requestService);

	@Test
	void listsOverdueRequestsWithTheMostOverdueFirst() {
		SupportRequest twoHoursLate = requestDueInHours(1L, -2);
		SupportRequest fiveHoursLate = requestDueInHours(2L, -5);
		when(requestService.search(null, null)).thenReturn(List.of(twoHoursLate, fiveHoursLate));

		List<OverdueRequest> result = overdueService.findOverdue();

		assertEquals(List.of(2L, 1L), result.stream().map(OverdueRequest::requestId).toList());
		assertEquals(5, result.get(0).hoursOverdue());
	}

	@Test
	void ignoresClosedRequestsAndRequestsStillInTime() {
		SupportRequest closed = requestDueInHours(1L, -2);
		closed.setStatus(RequestStatus.CLOSED);
		SupportRequest inTime = requestDueInHours(2L, 3);
		when(requestService.search(null, null)).thenReturn(List.of(closed, inTime));

		assertTrue(overdueService.findOverdue().isEmpty());
	}

	private SupportRequest requestDueInHours(Long id, int hours) {
		LocalDateTime now = LocalDateTime.now();
		SupportRequest request = new Incident(id, "Test", "Test", Priority.HIGH, 1L, now.minusDays(1));
		request.setDeadline(now.plusHours(hours));
		return request;
	}

}
