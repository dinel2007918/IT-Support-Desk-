package com.w2182029.support_desk.controller;

import java.util.List;
import java.util.Map;

import com.w2182029.support_desk.dto.CreateSupportRequest;
import com.w2182029.support_desk.dto.UpdateSupportRequest;
import com.w2182029.support_desk.model.Priority;
import com.w2182029.support_desk.model.RequestStatus;
import com.w2182029.support_desk.model.SupportRequest;
import com.w2182029.support_desk.service.SupportRequestService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/requests")
public class SupportRequestController {

	private final SupportRequestService requestService;

	public SupportRequestController(SupportRequestService requestService) {
		this.requestService = requestService;
	}

	@Operation(summary = "List requests, with optional status and priority filters")
	@GetMapping
	public List<SupportRequest> search(@RequestParam(required = false) RequestStatus status,
			@RequestParam(required = false) Priority priority) {
		return requestService.search(status, priority);
	}

	@Operation(summary = "Count the requests in each status")
	@GetMapping("/summary")
	public Map<RequestStatus, Long> countByStatus() {
		return requestService.countByStatus();
	}

	@Operation(summary = "Get one request by ID")
	@GetMapping("/{id}")
	public SupportRequest findById(@PathVariable Long id) {
		return requestService.findById(id);
	}

	@Operation(summary = "Log a request and set its SLA deadline")
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public SupportRequest create(@RequestBody CreateSupportRequest body) {
		return requestService.create(body.toSupportRequest());
	}

	@Operation(summary = "Update a request's title, description and priority")
	@PutMapping("/{id}")
	public SupportRequest update(@PathVariable Long id, @RequestBody UpdateSupportRequest body) {
		return requestService.update(id, body.title(), body.description(), body.priority());
	}

	@Operation(summary = "Assign an available agent to a request")
	@PutMapping("/{id}/assign/{agentId}")
	public SupportRequest assign(@PathVariable Long id, @PathVariable Long agentId) {
		return requestService.assign(id, agentId);
	}

	@Operation(summary = "Close a request")
	@PutMapping("/{id}/close")
	public SupportRequest close(@PathVariable Long id) {
		return requestService.close(id);
	}

	@Operation(summary = "Delete a request")
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id) {
		requestService.delete(id);
	}

}
