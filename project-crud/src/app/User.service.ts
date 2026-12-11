import { inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

export interface NewUser {
  nom: string;
  prenom: string;
  mail: string;
  username: string;
  password: string;
}

export interface User extends Omit<NewUser, 'password'> {
  id: number;
}

@Injectable({ providedIn: 'root' })
export class UserService {
  private http = inject(HttpClient);
  private url = '/api/utilisateurs';

  getAll()                         { return this.http.get<User[]>(this.url); }
  getOne(id: number)                { return this.http.get<User>(`${this.url}/${id}`); }
  create(user: NewUser)             { return this.http.post<User>(this.url, user); }
  update(id: number, user: NewUser) { return this.http.put<User>(`${this.url}/${id}`, user); }
  patch(id: number, part: Partial<NewUser>) { return this.http.patch<User>(`${this.url}/${id}`, part); }
  delete(id: number)                { return this.http.delete<void>(`${this.url}/${id}`); }
}
