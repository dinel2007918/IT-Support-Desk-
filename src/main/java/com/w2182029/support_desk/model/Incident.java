package com.w2182029.support_desk.model;

import java.time.LocalDateTime;

/**
 * Something is broken and needs fixing, so it gets no extra time.
 */
public class Incident extends SupportRequest {

	public Incident(Long id, String title, String description, Priority priority,
			Long customerId, LocalDateTime createdAt) {
		super(id, title, description, priority, customerId, createdAt);
	}

	@Override
	public int extraHours() {
		return 0;
	}

}
