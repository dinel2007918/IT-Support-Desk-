package com.w2182029.support_desk.controller;

import java.util.List;

import com.w2182029.support_desk.model.Agent;
import com.w2182029.support_desk.service.AgentService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/agents")
public class AgentController {

	private final AgentService agentService;

	public AgentController(AgentService agentService) {
		this.agentService = agentService;
	}

	@Operation(summary = "List all agents")
	@GetMapping
	public List<Agent> findAll() {
		return agentService.findAll();
	}

	@Operation(summary = "Get one agent by ID")
	@GetMapping("/{id}")
	public Agent findById(@PathVariable Long id) {
		return agentService.findById(id);
	}

	@Operation(summary = "Create an agent")
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Agent create(@RequestBody Agent agent) {
		return agentService.create(agent);
	}

	@Operation(summary = "Update an agent's details and availability")
	@PutMapping("/{id}")
	public Agent update(@PathVariable Long id, @RequestBody Agent agent) {
		return agentService.update(id, agent);
	}

	@Operation(summary = "Delete an agent")
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id) {
		agentService.delete(id);
	}

}
