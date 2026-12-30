package com.w2182029.support_desk.model;

import java.time.LocalDateTime;

/**
 * A change to an existing system, which needs planning and approval.
 */
public class ChangeRequest extends SupportRequest {

	public ChangeRequest(Long id, String title, String description, Priority priority,
			Long customerId, LocalDateTime createdAt) {
		super(id, title, description, priority, customerId, createdAt);
	}

	@Override
	public int extraHours() {
		return 48;
	}

}
