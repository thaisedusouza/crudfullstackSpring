import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

// Aqui definimos o que o Curso tem (igualzinho ao que vem do Java)
export interface Curso {
  id?: number;
  nome: string;
  cargaHoraria: number;
  ativo: boolean;
}

@Injectable({
  providedIn: 'root'
})
export class CursosService {

  // Apontando direto para a porta 8082 do microsserviço de Cursos!
  private api = 'http://localhost:8082/api/cursos';

  constructor(private http: HttpClient) { }

  // Função que vai no Docker buscar a lista de cursos
  listar(): Observable<Curso[]> {
    return this.http.get<Curso[]>(this.api);
  }
}