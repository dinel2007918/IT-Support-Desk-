package com.w2182029.support_desk.dto;

import java.time.LocalDateTime;

import com.w2182029.support_desk.exception.BadRequestException;
import com.w2182029.support_desk.model.ChangeRequest;
import com.w2182029.support_desk.model.Incident;
import com.w2182029.support_desk.model.Priority;
import com.w2182029.support_desk.model.ServiceRequest;
import com.w2182029.support_desk.model.SupportRequest;

public record CreateSupportRequest(RequestType type, String title, String description,
		Priority priority, Long customerId) {

	public SupportRequest toSupportRequest() {
		if (type == null) {
			throw new BadRequestException("Request type is required");
		}
		if (customerId == null) {
			throw new BadRequestException("Customer ID is required");
		}
		LocalDateTime now = LocalDateTime.now();
		return switch (type) {
			case INCIDENT -> new Incident(null, title, description, priority, customerId, now);
			case SERVICE_REQUEST -> new ServiceRequest(null, title, description, priority, customerId, now);
			case CHANGE_REQUEST -> new ChangeRequest(null, title, description, priority, customerId, now);
		};
	}

}
