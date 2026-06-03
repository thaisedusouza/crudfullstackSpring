import { Component, OnInit } from '@angular/core';
import { CursosService, Curso } from '../cursos.service';

@Component({
  selector: 'app-cursos',
  templateUrl: './cursos.component.ts.html', // apontando para o html que vamos criar
  styleUrls: []
})
export class CursosComponent implements OnInit {

  cursos: Curso[] = [];
  loading = true;
  error = '';

  constructor(private cursosService: CursosService) { }

  ngOnInit(): void {
    this.cursosService.listar().subscribe({
      next: (dados) => {
        this.cursos = dados;
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Não foi possível carregar os cursos.';
        this.loading = false;
      }
    });
  }
}