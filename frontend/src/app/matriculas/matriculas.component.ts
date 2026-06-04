import { Component, OnInit } from '@angular/core';
import { MatriculasService, Matricula } from '../matricula.service';

@Component({
  selector: 'app-matriculas',
  templateUrl: './matriculas.component.html',
  styleUrls: []
})
export class MatriculasComponent implements OnInit {

  matriculas: Matricula[] = [];
  loading = true;
  error = '';

  constructor(private matriculasService: MatriculasService) { }

  ngOnInit(): void {
    this.matriculasService.listar().subscribe({
      next: (dados: Matricula[]) => {
        this.matriculas = dados;
        this.loading = false;
      },
      error: (err: any) => {
        this.error = 'Não foi possível carregar as matrículas.';
        this.loading = false;
      }
    });
  }
}