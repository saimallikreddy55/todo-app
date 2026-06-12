import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatCheckboxModule } from '@angular/material/checkbox';
import { MatChipsModule } from '@angular/material/chips';
import { MatIconModule } from '@angular/material/icon';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { RouterLink } from '@angular/router';
import { TodoService } from '../../../core/services/todo.service';
import { AuthService } from '../../../core/services/auth.service';
import { Todo, TodoRequest } from '../../../core/models/todo.model';
import { NavbarComponent } from '../../../shared/components/navbar/navbar.component';

type FilterType = 'ALL' | 'ACTIVE' | 'COMPLETED';

@Component({
  selector: 'app-todo-list',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    RouterLink,
    MatButtonModule,
    MatFormFieldModule,
    MatInputModule,
    MatCheckboxModule,
    MatChipsModule,
    MatIconModule,
    MatProgressSpinnerModule,
    NavbarComponent,
  ],
  templateUrl: './todo-list.component.html',
  styleUrls: ['./todo-list.component.scss'],
})
export class TodoListComponent implements OnInit {
  todos: Todo[] = []; // All todos from API
  filter: FilterType = 'ALL'; // Current active filter
  isLoading = false;
  addForm: FormGroup;
  editingId: number | null = null; // ID of the todo being edited
  editForm: FormGroup;
  username = '';

  constructor(
    private todoService: TodoService,
    private authService: AuthService,
    private fb: FormBuilder,
  ) {
    this.addForm = this.fb.group({
      title: ['', [Validators.required, Validators.maxLength(200)]],
      description: [''],
      priority: ['MEDIUM'],
    });
    this.editForm = this.fb.group({
      title: ['', [Validators.required]],
      description: [''],
      priority: ['MEDIUM'],
      completed: [false],
    });
  }

  // ngOnInit runs after the component is constructed and DI is complete
  // Equivalent to Yii's init() or beforeAction()
  ngOnInit(): void {
    const user = this.authService.getCurrentUser();
    this.username = user?.username || '';
    this.loadTodos();
  }

  loadTodos(): void {
    this.isLoading = true;
    this.todoService.getAll().subscribe({
      next: (data) => {
        this.todos = data;
        this.isLoading = false;
      },
      error: () => {
        this.isLoading = false;
      },
    });
  }

  // Computed property: returns filtered list based on current filter
  get filteredTodos(): Todo[] {
    switch (this.filter) {
      case 'ACTIVE':
        return this.todos.filter((t) => !t.completed);
      case 'COMPLETED':
        return this.todos.filter((t) => t.completed);
      default:
        return this.todos;
    }
  }

  get activeCount(): number {
    return this.todos.filter((t) => !t.completed).length;
  }

  setFilter(f: FilterType): void {
    this.filter = f;
  }

  addTodo(): void {
    if (this.addForm.invalid) return;
    const req: TodoRequest = {
      title: this.addForm.value.title,
      description: this.addForm.value.description,
      priority: this.addForm.value.priority,
      completed: false,
    };
    this.todoService.create(req).subscribe({
      next: (todo) => {
        this.todos.unshift(todo); // Add to front of list
        this.addForm.reset({ priority: 'MEDIUM' });
      },
    });
  }

  toggleComplete(todo: Todo): void {
    this.todoService.toggle(todo.id).subscribe({
      next: (updated) => {
        const idx = this.todos.findIndex((t) => t.id === updated.id);
        if (idx > -1) this.todos[idx] = updated;
      },
    });
  }

  startEdit(todo: Todo): void {
    this.editingId = todo.id;
    this.editForm.patchValue({
      title: todo.title,
      description: todo.description || '',
      priority: todo.priority,
      completed: todo.completed,
    });
  }

  saveEdit(id: number): void {
    if (this.editForm.invalid) return;
    this.todoService.update(id, this.editForm.value).subscribe({
      next: (updated) => {
        const idx = this.todos.findIndex((t) => t.id === id);
        if (idx > -1) this.todos[idx] = updated;
        this.editingId = null;
      },
    });
  }

  cancelEdit(): void {
    this.editingId = null;
  }

  deleteTodo(id: number): void {
    if (!confirm('Delete this todo?')) return;
    this.todoService.delete(id).subscribe({
      next: () => {
        this.todos = this.todos.filter((t) => t.id !== id);
      },
    });
  }
}
