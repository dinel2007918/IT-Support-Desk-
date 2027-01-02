package com.w2182029.support_desk.exception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<Map<String, String>> handleNotFound(NotFoundException exception) {
		return buildResponse(HttpStatus.NOT_FOUND, exception);
	}

	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<Map<String, String>> handleBadRequest(BadRequestException exception) {
		return buildResponse(HttpStatus.BAD_REQUEST, exception);
	}

	@ExceptionHandler(ConflictException.class)
	public ResponseEntity<Map<String, String>> handleConflict(ConflictException exception) {
		return buildResponse(HttpStatus.CONFLICT, exception);
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<Map<String, String>> handleUnreadableJson(HttpMessageNotReadableException exception) {
		return buildResponse(HttpStatus.BAD_REQUEST,
				new BadRequestException("The JSON is invalid, or a field is missing or has a wrong value"));
	}

	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	public ResponseEntity<Map<String, String>> handleWrongParameter(MethodArgumentTypeMismatchException exception) {
		return buildResponse(HttpStatus.BAD_REQUEST,
				new BadRequestException("Invalid value for " + exception.getName() + ": " + exception.getValue()));
	}

	private ResponseEntity<Map<String, String>> buildResponse(HttpStatus status, RuntimeException exception) {
		return ResponseEntity.status(status).body(Map.of("message", exception.getMessage()));
	}

}
