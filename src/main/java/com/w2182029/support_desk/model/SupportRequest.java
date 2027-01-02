package com.w2182029.support_desk.model;

import java.time.LocalDateTime;

/**
 * The common parent of every type of request sent to the support desk.
 */
public abstract class SupportRequest {

	private Long id;
	private String title;
	private String description;
	private Priority priority;
	private RequestStatus status;
	private final Long customerId;
	private Long agentId;
	private final LocalDateTime createdAt;
	private LocalDateTime deadline;

	protected SupportRequest(Long id, String title, String description, Priority priority,
			Long customerId, LocalDateTime createdAt) {
		this.id = id;
		this.title = title;
		this.description = description;
		this.priority = priority;
		this.status = RequestStatus.OPEN;
		this.customerId = customerId;
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getType() {
		return getClass().getSimpleName();
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Priority getPriority() {
		return priority;
	}

	public void setPriority(Priority priority) {
		this.priority = priority;
	}

	public RequestStatus getStatus() {
		return status;
	}

	public void setStatus(RequestStatus status) {
		this.status = status;
	}

	public Long getCustomerId() {
		return customerId;
	}

	public Long getAgentId() {
		return agentId;
	}

	public void setAgentId(Long agentId) {
		this.agentId = agentId;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public LocalDateTime getDeadline() {
		return deadline;
	}

	public void setDeadline(LocalDateTime deadline) {
		this.deadline = deadline;
	}

	/**
	 * Hours this type of request adds to the time allowed by its priority.
	 */
	public abstract int extraHours();

}
