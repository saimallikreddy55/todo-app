import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Note, NoteRequest } from '../models/note.model';

@Injectable({ providedIn: 'root' })
export class NoteService {
  private readonly API = `${environment.apiUrl}/api/notes`;

  constructor(private http: HttpClient) {}

  getAll(): Observable<Note[]> {
    return this.http.get<Note[]>(this.API);
  }

  getById(id: number): Observable<Note> {
    return this.http.get<Note>(`${this.API}/${id}`);
  }

  create(request: NoteRequest): Observable<Note> {
    return this.http.post<Note>(this.API, request);
  }

  update(id: number, request: NoteRequest): Observable<Note> {
    return this.http.put<Note>(`${this.API}/${id}`, request);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.API}/${id}`);
  }
}
