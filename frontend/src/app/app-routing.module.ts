import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { PessoasComponent } from './pessoas/pessoas.component';
import { CursosComponent } from './cursos/cursos.component';
import { MatriculasComponent } from './matriculas/matriculas.component'; // Importando Matrículas

const routes: Routes = [
  { path: 'pessoas', component: PessoasComponent },
  { path: 'cursos', component: CursosComponent },
  { path: 'matriculas', component: MatriculasComponent }, // Nova rota configurada!
  { path: '', redirectTo: 'pessoas', pathMatch: 'full' },
  { path: '**', redirectTo: '' }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }