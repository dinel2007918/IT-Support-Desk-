package com.w2182029.support_desk.controller;

import java.util.List;

import com.w2182029.support_desk.dto.CreateNote;
import com.w2182029.support_desk.model.Note;
import com.w2182029.support_desk.service.NoteService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NoteController {

	private final NoteService noteService;

	public NoteController(NoteService noteService) {
		this.noteService = noteService;
	}

	@Operation(summary = "List all notes for a request")
	@GetMapping("/requests/{requestId}/notes")
	public List<Note> findByRequestId(@PathVariable Long requestId) {
		return noteService.findByRequestId(requestId);
	}

	@Operation(summary = "Add a note to a request")
	@PostMapping("/requests/{requestId}/notes")
	@ResponseStatus(HttpStatus.CREATED)
	public Note create(@PathVariable Long requestId, @RequestBody CreateNote body) {
		return noteService.create(requestId, body.text());
	}

	@Operation(summary = "Get one note by ID")
	@GetMapping("/notes/{id}")
	public Note findById(@PathVariable Long id) {
		return noteService.findById(id);
	}

	@Operation(summary = "Delete a note")
	@DeleteMapping("/notes/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id) {
		noteService.delete(id);
	}

}
