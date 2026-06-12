import { CanActivateFn, Router } from '@angular/router';
import { inject } from '@angular/core';
import { AuthService } from '../services/auth.service';

// Functional guard — returns true to allow navigation, false or redirect to block
export const authGuard: CanActivateFn = (route, state) => {
  const auth = inject(AuthService);
  const router = inject(Router);

  if (auth.isAuthenticated()) {
    return true; // Allow access to the route
  }

  // Redirect to login, preserving the intended URL as a query param
  router.navigate(['/login'], { queryParams: { returnUrl: state.url } });
  return false;
};
