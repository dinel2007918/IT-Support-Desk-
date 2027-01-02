package com.w2182029.support_desk.controller;

import java.util.List;

import com.w2182029.support_desk.dto.OverdueRequest;
import com.w2182029.support_desk.service.OverdueService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OverdueController {

	private final OverdueService overdueService;

	public OverdueController(OverdueService overdueService) {
		this.overdueService = overdueService;
	}

	@Operation(summary = "List unclosed requests that have passed their deadline, most overdue first")
	@GetMapping("/requests/overdue")
	public List<OverdueRequest> findOverdue() {
		return overdueService.findOverdue();
	}

}
