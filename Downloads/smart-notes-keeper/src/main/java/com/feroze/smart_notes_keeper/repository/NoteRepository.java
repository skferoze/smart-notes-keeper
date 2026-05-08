package com.feroze.smart_notes_keeper.repository;

import com.feroze.smart_notes_keeper.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoteRepository extends JpaRepository<Note, Long> {
}