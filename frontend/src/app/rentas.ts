import { Component, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ApiService } from './api.service';
import { Cliente, Vehiculo, Renta } from './modelos';

@Component({
  selector: 'app-rentas',
  imports: [FormsModule],
  templateUrl: './rentas.html'
})
export class Rentas {

  rentas = signal<Renta[]>([]);
  clientes = signal<Cliente[]>([]);
  vehiculos = signal<Vehiculo[]>([]);
  mensaje = signal('');
  guardando = signal(false);

  clienteId: number | null = null;
  vehiculoId: number | null = null;
  fechaFin = '';

  constructor(private api: ApiService) {}

  ngOnInit() {
    this.cargar();
  }

  async cargar() {
    try {
      this.rentas.set(
        await this.api.get<Renta[]>('/rentas')
      );

      this.clientes.set(
        await this.api.get<Cliente[]>('/clientes')
      );

      this.vehiculos.set(
        await this.api.get<Vehiculo[]>('/vehiculos/disponibles')
      );
    } catch {
      this.mensaje.set('No se pudieron cargar los datos');
    }
  }

  async registrar() {
    this.guardando.set(true);

    try {
      await this.api.post('/rentas', {
        clienteId: this.clienteId,
        vehiculoId: this.vehiculoId,
        fechaFin: this.fechaFin
      });

      this.clienteId = null;
      this.vehiculoId = null;
      this.fechaFin = '';

      this.mensaje.set('Renta registrada correctamente');
      await this.cargar();

    } catch {
      this.mensaje.set('No se pudo registrar la renta. Revisa los datos.');
    } finally {
      this.guardando.set(false);
    }
  }

  async devolver(id: number, estado: string) {
    this.guardando.set(true);

    try {
      await this.api.put(
        '/rentas/' + id + '/devolucion?estadoVehiculo=' + estado,
        {}
      );

      this.mensaje.set('Devolución registrada correctamente');
      await this.cargar();

    } catch {
      this.mensaje.set('No se pudo registrar la devolución');
    } finally {
      this.guardando.set(false);
    }
  }
}