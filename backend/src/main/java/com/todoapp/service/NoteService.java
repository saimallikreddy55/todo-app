package com.todoapp.service;

import com.todoapp.dto.NoteRequest;
import com.todoapp.dto.NoteResponse;
import com.todoapp.entity.Note;
import com.todoapp.entity.User;
import com.todoapp.exception.ResourceNotFoundException;
import com.todoapp.repository.NoteRepository;
import com.todoapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NoteService {

    private final NoteRepository noteRepository;
    private final UserRepository userRepository;

    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    public NoteResponse createNote(NoteRequest request, String email) {
        User user = getUserByEmail(email);
        Note note = new Note();
        note.setTitle(request.getTitle());
        note.setBody(request.getBody());
        note.setUser(user);
        return NoteResponse.from(noteRepository.save(note));
    }

    public List<NoteResponse> getAllNotes(String email) {
        User user = getUserByEmail(email);
        return noteRepository.findByUser(user)
                .stream()
                .map(NoteResponse::from)
                .collect(Collectors.toList());
    }

    public NoteResponse getNoteById(Long id, String email) {
        User user = getUserByEmail(email);
        Note note = noteRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Note not found with id: " + id));
        return NoteResponse.from(note);
    }

    public NoteResponse updateNote(Long id, NoteRequest request, String email) {
        User user = getUserByEmail(email);
        Note note = noteRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Note not found with id: " + id));
        note.setTitle(request.getTitle());
        note.setBody(request.getBody());
        return NoteResponse.from(noteRepository.save(note));
    }

    public void deleteNote(Long id, String email) {
        User user = getUserByEmail(email);
        Note note = noteRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Note not found with id: " + id));
        noteRepository.delete(note);
    }
}