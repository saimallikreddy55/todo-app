import { Routes } from '@angular/router';
import { authGuard } from './core/guards/auth.guard';

// Lazy loading with loadComponent: Angular only downloads the component bundle
// when the user navigates to that route (improves initial load time)
export const routes: Routes = [
  { path: '', redirectTo: '/todos', pathMatch: 'full' },
  {
    path: 'login',
    loadComponent: () =>
      import('./features/auth/login/login.component').then((m) => m.LoginComponent),
  },
  {
    path: 'register',
    loadComponent: () =>
      import('./features/auth/register/register.component').then((m) => m.RegisterComponent),
  },
  {
    path: 'todos',
    loadComponent: () =>
      import('./features/todos/todo-list/todo-list.component').then((m) => m.TodoListComponent),
    canActivate: [authGuard], // Requires authentication
  },
  {
    path: 'notes',
    loadComponent: () =>
      import('./features/notes/note-list/note-list.component').then((m) => m.NoteListComponent),
    canActivate: [authGuard],
  },
  { path: '**', redirectTo: '/todos' },
];
