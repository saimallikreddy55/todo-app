package com.todoapp.dto;

import com.todoapp.entity.Note;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class NoteResponse {
    private Long id;
    private String title;
    private String body;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static NoteResponse from(Note note) {
        NoteResponse r = new NoteResponse();
        r.setId(note.getId());
        r.setTitle(note.getTitle());
        r.setBody(note.getBody());
        r.setCreatedAt(note.getCreatedAt());
        r.setUpdatedAt(note.getUpdatedAt());
        return r;
    }
}