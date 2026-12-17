import { Component, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ApiService } from './api.service';
import { Vehiculos } from './vehiculos';
import { Clientes } from './clientes';
import { Rentas } from './rentas';
import { Reportes } from './reportes';

@Component({
  selector: 'app-root',
  imports: [FormsModule, Vehiculos, Clientes, Rentas, Reportes],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {

  numeroEmpleado = '';
  password = '';
  nombre = signal('');
  error = signal('');
  seccion = signal('vehiculos');

  constructor(private api: ApiService) {}

  async iniciarSesion() {
    this.error.set('');

    try {
      const respuesta = await this.api.iniciarSesion(
        this.numeroEmpleado, this.password
      );

      this.nombre.set(respuesta.nombreCompleto);
      this.password = '';
    } catch {
      this.error.set('Credenciales incorrectas o servidor no disponible');
    }
  }

  cerrarSesion() {
    this.api.cerrarSesion();
    this.nombre.set('');
    this.password = '';
  }
}