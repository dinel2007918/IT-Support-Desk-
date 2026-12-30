package com.w2182029.support_desk.model;

import java.time.LocalDateTime;

/**
 * A customer needs something new, such as software or access.
 */
public class ServiceRequest extends SupportRequest {

	public ServiceRequest(Long id, String title, String description, Priority priority,
			Long customerId, LocalDateTime createdAt) {
		super(id, title, description, priority, customerId, createdAt);
	}

	@Override
	public int extraHours() {
		return 24;
	}

}
