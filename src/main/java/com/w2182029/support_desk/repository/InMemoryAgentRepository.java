package com.w2182029.support_desk.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.w2182029.support_desk.model.Agent;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryAgentRepository implements AgentRepository {

	private final Map<Long, Agent> agents = new HashMap<>();
	private long nextId = 1;

	public InMemoryAgentRepository() {
		save(new Agent(null, "Kasun Fernando", "kasun@example.com", true));
		save(new Agent(null, "Maria Lopez", "maria@example.com", false));
		save(new Agent(null, "David Brown", "david@example.com", true));
		save(new Agent(null, "Priya Nair", "priya@example.com", true));
		save(new Agent(null, "Tom Evans", "tom@example.com", false));
	}

	@Override
	public List<Agent> findAll() {
		return new ArrayList<>(agents.values());
	}

	@Override
	public Optional<Agent> findById(Long id) {
		return Optional.ofNullable(agents.get(id));
	}

	@Override
	public Agent save(Agent agent) {
		if (agent.getId() == null) {
			agent.setId(nextId);
			nextId++;
		}
		agents.put(agent.getId(), agent);
		return agent;
	}

	@Override
	public void deleteById(Long id) {
		agents.remove(id);
	}

}
