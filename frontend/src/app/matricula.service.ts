import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

// Modelo de como a Matrícula vem do Java (juntando Pessoa e Curso)
export interface Matricula {
  id?: number;
  pessoaNome: string;
  cursoNome: string;
  dataMatricula: string;
}

@Injectable({
  providedIn: 'root'
})
export class MatriculasService {

  // Apontando direto para a porta 8083 do microsserviço de Matrículas!
  private api = 'http://localhost:8083/api/matriculas';

  constructor(private http: HttpClient) { }

  listar(): Observable<Matricula[]> {
    return this.http.get<Matricula[]>(this.api);
  }
}import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

// Modelo de como a Matrícula vem do Java (juntando Pessoa e Curso)
export interface Matricula {
  id?: number;
  pessoaNome: string;
  cursoNome: string;
  dataMatricula: string;
}

@Injectable({
  providedIn: 'root'
})
export class MatriculasService {

  // Apontando direto para a porta 8083 do microsserviço de Matrículas!
  private api = 'http://localhost:8083/api/matriculas';

  constructor(private http: HttpClient) { }

  listar(): Observable<Matricula[]> {
    return this.http.get<Matricula[]>(this.api);
  }
}