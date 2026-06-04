import { Component, OnInit } from '@angular/core';
import { CursosService, Curso } from '../curso.service';

@Component({
  selector: 'app-cursos',
  templateUrl: './cursos.component.html',
  styleUrls: []
})
export class CursosComponent implements OnInit {

  cursos: Curso[] = [];
  loading = true;
  error = '';

  constructor(private cursosService: CursosService) { }

  ngOnInit(): void {
    this.cursosService.listar().subscribe({
      next: (dados: Curso[]) => {
        this.cursos = dados;
        this.loading = false;
      },
      error: (err: any) => {
        this.error = 'Não foi possível carregar os cursos.';
        this.loading = false;
      }
    });
  }
}