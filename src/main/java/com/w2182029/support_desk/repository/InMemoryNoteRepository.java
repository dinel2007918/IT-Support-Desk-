package com.w2182029.support_desk.repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.w2182029.support_desk.model.Note;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryNoteRepository implements NoteRepository {

	private final Map<Long, Note> notes = new HashMap<>();
	private long nextId = 1;

	public InMemoryNoteRepository() {
		LocalDateTime now = LocalDateTime.now();
		save(new Note(null, 1L, "Asked the customer to try another charger", now));
		save(new Note(null, 1L, "New charger did not help, checking the battery", now));
		save(new Note(null, 2L, "Restarting the email server", now));
		save(new Note(null, 4L, "Waiting for a quote for the new routers", now));
		save(new Note(null, 5L, "Password reset and customer can log in", now.minusDays(1)));
	}

	@Override
	public List<Note> findAll() {
		return new ArrayList<>(notes.values());
	}

	@Override
	public Optional<Note> findById(Long id) {
		return Optional.ofNullable(notes.get(id));
	}

	@Override
	public List<Note> findByRequestId(Long requestId) {
		return notes.values().stream()
				.filter(note -> note.getRequestId().equals(requestId))
				.toList();
	}

	@Override
	public Note save(Note note) {
		if (note.getId() == null) {
			note.setId(nextId);
			nextId++;
		}
		notes.put(note.getId(), note);
		return note;
	}

	@Override
	public void deleteById(Long id) {
		notes.remove(id);
	}

}
