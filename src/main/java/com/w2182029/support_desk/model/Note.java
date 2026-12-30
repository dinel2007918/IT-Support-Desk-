package com.w2182029.support_desk.model;

import java.time.LocalDateTime;

/**
 * A comment added to a support request while it is being worked on.
 */
public class Note {

	private Long id;
	private Long requestId;
	private String text;
	private LocalDateTime createdAt;

	public Note(Long id, Long requestId, String text, LocalDateTime createdAt) {
		this.id = id;
		this.requestId = requestId;
		this.text = text;
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getRequestId() {
		return requestId;
	}

	public void setRequestId(Long requestId) {
		this.requestId = requestId;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

}
