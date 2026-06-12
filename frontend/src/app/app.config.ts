import { ApplicationConfig } from '@angular/core';
import { provideRouter } from '@angular/router';
import { provideHttpClient, withInterceptors } from '@angular/common/http';
import { provideAnimations } from '@angular/platform-browser/animations';
import { routes } from './app.routes';
import { authInterceptor } from './core/interceptors/auth.interceptor';

// This replaces AppModule — pure function-based configuration
export const appConfig: ApplicationConfig = {
  providers: [
    provideRouter(routes),
    // Register our auth interceptor — applies to ALL HttpClient calls
    provideHttpClient(withInterceptors([authInterceptor])),
    provideAnimations(), // Required for Angular Material animations
  ],
};
