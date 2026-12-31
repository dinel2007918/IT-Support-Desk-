package com.w2182029.support_desk.service;

import java.time.LocalDateTime;
import java.util.List;

import com.w2182029.support_desk.exception.BadRequestException;
import com.w2182029.support_desk.exception.ConflictException;
import com.w2182029.support_desk.exception.NotFoundException;
import com.w2182029.support_desk.model.Note;
import com.w2182029.support_desk.model.RequestStatus;
import com.w2182029.support_desk.model.SupportRequest;
import com.w2182029.support_desk.repository.NoteRepository;
import org.springframework.stereotype.Service;

@Service
public class NoteService {

	private final NoteRepository noteRepository;
	private final SupportRequestService requestService;

	public NoteService(NoteRepository noteRepository, SupportRequestService requestService) {
		this.noteRepository = noteRepository;
		this.requestService = requestService;
	}

	public List<Note> findByRequestId(Long requestId) {
		requestService.findById(requestId);
		return noteRepository.findByRequestId(requestId);
	}

	public Note findById(Long id) {
		return noteRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("Note " + id + " not found"));
	}

	public Note create(Long requestId, String text) {
		SupportRequest request = requestService.findById(requestId);
		if (request.getStatus() == RequestStatus.CLOSED) {
			throw new ConflictException("Request " + requestId + " is closed, so notes cannot be added");
		}
		if (text == null || text.isBlank()) {
			throw new BadRequestException("Note text must not be empty");
		}
		return noteRepository.save(new Note(null, requestId, text, LocalDateTime.now()));
	}

	public void delete(Long id) {
		findById(id);
		noteRepository.deleteById(id);
	}

}
