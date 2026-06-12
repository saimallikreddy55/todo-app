import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Todo, TodoRequest } from '../models/todo.model';

@Injectable({ providedIn: 'root' })
export class TodoService {
  private readonly API = `${environment.apiUrl}/api/todos`;

  // HttpClient is injected by Angular's DI system — like $this->client in a Yii service
  constructor(private http: HttpClient) {}

  // Each method returns an Observable — like a Promise but cancellable and composable
  // The HTTP call is NOT executed until someone subscribes (lazy execution)
  getAll(): Observable<Todo[]> {
    return this.http.get<Todo[]>(this.API);
  }

  getById(id: number): Observable<Todo> {
    return this.http.get<Todo>(`${this.API}/${id}`);
  }

  create(request: TodoRequest): Observable<Todo> {
    return this.http.post<Todo>(this.API, request);
  }

  update(id: number, request: TodoRequest): Observable<Todo> {
    return this.http.put<Todo>(`${this.API}/${id}`, request);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.API}/${id}`);
  }

  toggle(id: number): Observable<Todo> {
    return this.http.patch<Todo>(`${this.API}/${id}/toggle`, {});
  }
}
