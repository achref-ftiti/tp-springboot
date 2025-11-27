import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { NgIf } from '@angular/common';
@Component({
  selector: 'app-login',
  standalone: true,
  imports: [ReactiveFormsModule, NgIf],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.scss']
})
export class LoginComponent {

  form!: FormGroup; // déclaration sans initialisation pour TypeScript
  feedback: { type: 'success' | 'error'; message: string } | null = null;
  loading = false;

  constructor(
    private fb: FormBuilder,
    private auth: AuthService,
    private router: Router
  ) {
    // Initialisation du formulaire DANS le constructeur
    this.form = this.fb.group({
      username: ['', Validators.required],
      password: ['', Validators.required]
    });
  }

  onSubmit() {
    if (this.form.invalid) return; 

    const data = this.form.value as { username: string; password: string };
    this.loading = true;
    this.auth.login(data).subscribe({
      next: res => {
        this.loading = false;
        this.auth.saveToken(res.token); // sauvegarde le JWT
        this.router.navigate(['/students']); // redirige vers la liste des étudiants
      },
      error: () => {
        this.loading = false;
        this.feedback = { type: 'error', message: 'Invalid credentials' };
      }
    });
  }

  register() {
    if (this.form.invalid) return;
    const data = this.form.value as { username: string; password: string };
    this.loading = true;
    this.auth.register(data).subscribe({
      next: () => {
        this.loading = false;
        this.feedback = { type: 'success', message: 'Account created! You can now log in.' };
      },
      error: () => {
        this.loading = false;
        this.feedback = { type: 'error', message: 'Registration failed (username probably taken).' };
      }
    });
  }
}
