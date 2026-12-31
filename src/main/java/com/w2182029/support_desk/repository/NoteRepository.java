package com.w2182029.support_desk.repository;

import java.util.List;

import com.w2182029.support_desk.model.Note;

public interface NoteRepository extends CrudStore<Note, Long> {

	List<Note> findByRequestId(Long requestId);

}
