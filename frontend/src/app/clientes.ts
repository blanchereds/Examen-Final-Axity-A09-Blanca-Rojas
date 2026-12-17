import { Component, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ApiService } from './api.service';
import { Cliente } from './modelos';

@Component({
  selector: 'app-clientes',
  imports: [FormsModule],
  templateUrl: './clientes.html'
})
export class Clientes {

  clientes = signal<Cliente[]>([]);
  mensaje = signal('');

  idEditar: number | null = null;
  nombreCompleto = '';
  direccion = '';
  fechaNacimiento = '';
  telefono = '';

  constructor(private api: ApiService) {}

  ngOnInit() {
    this.cargar();
  }

  async cargar() {
    try {
      this.clientes.set(
        await this.api.get<Cliente[]>('/clientes')
      );
    } catch {
      this.mensaje.set('No se pudieron cargar los clientes');
    }
  }

  async guardar() {
    const datos = {
      nombreCompleto: this.nombreCompleto,
      direccion: this.direccion,
      fechaNacimiento: this.fechaNacimiento,
      telefono: this.telefono
    };

    try {
      if (this.idEditar === null) {
        await this.api.post('/clientes', datos);
      } else {
        await this.api.put('/clientes/' + this.idEditar, datos);
      }

      this.limpiar();
      this.mensaje.set('Cliente guardado correctamente');
      await this.cargar();

    } catch {
      this.mensaje.set('No se pudo guardar el cliente. Revisa los datos.');
    }
  }

  editar(c: Cliente) {
    this.idEditar = c.id;
    this.nombreCompleto = c.nombreCompleto;
    this.direccion = c.direccion;
    this.fechaNacimiento = c.fechaNacimiento;
    this.telefono = c.telefono;
  }

  limpiar() {
    this.idEditar = null;
    this.nombreCompleto = '';
    this.direccion = '';
    this.fechaNacimiento = '';
    this.telefono = '';
  }
}