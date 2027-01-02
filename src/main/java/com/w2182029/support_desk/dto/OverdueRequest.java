package com.w2182029.support_desk.dto;

import java.time.LocalDateTime;

import com.w2182029.support_desk.model.Priority;

/**
 * One line of the overdue report.
 */
public record OverdueRequest(Long requestId, String title, Priority priority, Long agentId,
		LocalDateTime deadline, long hoursOverdue) {
}
