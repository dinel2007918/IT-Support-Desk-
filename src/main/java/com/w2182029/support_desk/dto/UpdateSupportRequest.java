package com.w2182029.support_desk.dto;

import com.w2182029.support_desk.model.Priority;

/**
 * The JSON a user sends to change an existing request.
 */
public record UpdateSupportRequest(String title, String description, Priority priority) {
}
