import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { NoteService } from '../../../core/services/note.service';
import { Note, NoteRequest } from '../../../core/models/note.model';
import { NavbarComponent } from '../../../shared/components/navbar/navbar.component';

@Component({
  selector: 'app-note-list',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatButtonModule,
    MatFormFieldModule,
    MatInputModule,
    NavbarComponent,
  ],
  templateUrl: './note-list.component.html',
  styleUrls: ['./note-list.component.scss'],
})
export class NoteListComponent implements OnInit {
  notes: Note[] = [];
  isLoading = false;
  showAddForm = false;
  editingId: number | null = null;

  addForm: FormGroup;
  editForm: FormGroup;

  constructor(
    private noteService: NoteService,
    private fb: FormBuilder,
  ) {
    this.addForm = this.fb.group({
      title: ['', [Validators.required, Validators.maxLength(200)]],
      body: [''],
    });
    this.editForm = this.fb.group({
      title: ['', Validators.required],
      body: [''],
    });
  }

  ngOnInit(): void {
    this.loadNotes();
  }

  loadNotes(): void {
    this.isLoading = true;
    this.noteService.getAll().subscribe({
      next: (data) => {
        this.notes = data;
        this.isLoading = false;
      },
      error: () => {
        this.isLoading = false;
      },
    });
  }

  addNote(): void {
    if (this.addForm.invalid) return;
    this.noteService.create(this.addForm.value).subscribe({
      next: (note) => {
        this.notes.unshift(note);
        this.addForm.reset();
        this.showAddForm = false;
      },
    });
  }

  startEdit(note: Note): void {
    this.editingId = note.id;
    this.editForm.patchValue({ title: note.title, body: note.body || '' });
  }

  saveEdit(id: number): void {
    if (this.editForm.invalid) return;
    this.noteService.update(id, this.editForm.value).subscribe({
      next: (updated) => {
        const idx = this.notes.findIndex((n) => n.id === id);
        if (idx > -1) this.notes[idx] = updated;
        this.editingId = null;
      },
    });
  }

  deleteNote(id: number): void {
    if (!confirm('Delete this note?')) return;
    this.noteService.delete(id).subscribe({
      next: () => {
        this.notes = this.notes.filter((n) => n.id !== id);
      },
    });
  }
}
