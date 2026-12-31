package com.w2182029.support_desk.service;

import java.util.List;

import com.w2182029.support_desk.exception.BadRequestException;
import com.w2182029.support_desk.exception.NotFoundException;
import com.w2182029.support_desk.model.Agent;
import com.w2182029.support_desk.repository.AgentRepository;
import org.springframework.stereotype.Service;

@Service
public class AgentService {

	private final AgentRepository agentRepository;

	public AgentService(AgentRepository agentRepository) {
		this.agentRepository = agentRepository;
	}

	public List<Agent> findAll() {
		return agentRepository.findAll();
	}

	public Agent findById(Long id) {
		return agentRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("Agent " + id + " not found"));
	}

	public Agent create(Agent agent) {
		validate(agent);
		agent.setId(null);
		return agentRepository.save(agent);
	}

	public Agent update(Long id, Agent changes) {
		Agent agent = findById(id);
		validate(changes);
		agent.setName(changes.getName());
		agent.setEmail(changes.getEmail());
		agent.setAvailable(changes.isAvailable());
		return agentRepository.save(agent);
	}

	public void delete(Long id) {
		findById(id);
		agentRepository.deleteById(id);
	}

	private void validate(Agent agent) {
		if (agent.getName() == null || agent.getName().isBlank()) {
			throw new BadRequestException("Agent name must not be empty");
		}
		if (agent.getEmail() == null || !agent.getEmail().contains("@")) {
			throw new BadRequestException("Agent email must be a valid email address");
		}
	}

}
