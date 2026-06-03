import { Component, OnInit } from '@angular/core';
import { MatriculasService, Matricula } from '../matriculas.service';

@Component({
  selector: 'app-matriculas',
  templateUrl: './matriculas.component.ts.html', // apontando para o html que vamos criar
  styleUrls: []
})
export class MatriculasComponent implements OnInit {

  matriculas: Matricula[] = [];
  loading = true;
  error = '';

  constructor(private matriculasService: MatriculasService) { }

  ngOnInit(): void {
    this.matriculasService.listar().subscribe({
      next: (dados) => {
        this.matriculas = dados;
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Não foi possível carregar as matrículas.';
        this.loading = false;
      }
    });
  }
}