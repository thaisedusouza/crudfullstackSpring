import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Pessoa { id?: string; nome: string; email: string; }

@Injectable({ providedIn: 'root' })
export class PessoasService {
  // Mudamos aqui para apontar direto para o microsserviço de pessoas que está voando!
  private api = 'http://localhost:8081/api/pessoas'; 

  constructor(private http: HttpClient) {}

  listar(): Observable<Pessoa[]> {
    return this.http.get<Pessoa[]>(this.api);
  }
}