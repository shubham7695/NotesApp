package com.example.notesapp.service;

import com.example.notesapp.model.Note;
import com.example.notesapp.repository.NoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NoteService {
    private final NoteRepository repo;
    public NoteService(NoteRepository repo) { this.repo = repo; }

    public List<Note> findAll() { return repo.findAll(); }
    public Optional<Note> findById(Long id) { return repo.findById(id); }
    public Note save(Note note) { return repo.save(note); }
    public void delete(Long id) { repo.deleteById(id); }
}
