import { Component, signal } from '@angular/core';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { email, form, FormField, required, submit } from '@angular/forms/signals';
import { inject } from '@angular/core';
import { firstValueFrom } from 'rxjs';
import { UserService } from './User.service';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  styleUrl: './app.css',
  imports: [MatFormFieldModule, MatInputModule, MatButtonModule, FormField],
})
export class App {
  private userService = inject(UserService);
  protected model = signal({
    nom: '',
    prenom: '',
    mail: '',
    username: '',
    password: '',
  });

  protected userForm = form(this.model, p => {
    required(p.nom, { message: 'Nom requis' });
    required(p.prenom, { message: 'Prénom requis' });
    required(p.mail, { message: 'Email requis' });
    email(p.mail, { message: 'Email invalide' });
    required(p.username, { message: 'Username requis' });
    required(p.password, { message: 'Mot de passe requis' });
  });

  protected onSubmit(event: Event) {
    event.preventDefault();
    submit(this.userForm, async () => {
      try {
        const created = await firstValueFrom(this.userService.create(this.model()));
        console.log('Created:', created);
      } catch (err) {
        console.error('Request failed', err);
      }
    });
  }

}
