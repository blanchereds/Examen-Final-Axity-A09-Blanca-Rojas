import { Component, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ApiService } from './api.service';
import { Categoria, Vehiculo } from './modelos';

@Component({
  selector: 'app-vehiculos',
  imports: [FormsModule],
  templateUrl: './vehiculos.html'
})
export class Vehiculos {

  vehiculos = signal<Vehiculo[]>([]);
  categorias = signal<Categoria[]>([]);
  mensaje = signal('');

  idEditar: number | null = null;
  marca = '';
  modelo = '';
  placas = '';
  categoriaId: number | null = null;
  precioDia: number | null = null;
  estado = 'DISPONIBLE';

  soloDisponibles = false;

  constructor(private api: ApiService) {}

  ngOnInit() {
    this.cargar();
  }

  async cargar() {
    try {
      this.vehiculos.set(
        await this.api.get<Vehiculo[]>('/vehiculos')
      );

      this.categorias.set(
        await this.api.get<Categoria[]>('/vehiculos/categorias')
      );
    } catch {
      this.mensaje.set('No se pudieron cargar los vehículos');
    }
  }

  filtrarVehiculos() {
    if (this.soloDisponibles) {
      return this.vehiculos().filter(
        v => v.estado === 'DISPONIBLE'
      );
    }

    return this.vehiculos();
  }

  async guardar() {
    const datos = {
      marca: this.marca,
      modelo: this.modelo,
      placas: this.placas,
      categoria: { id: this.categoriaId },
      precioDia: this.precioDia,
      estado: this.estado
    };

    try {
      if (this.idEditar === null) {
        await this.api.post('/vehiculos', datos);
      } else {
        await this.api.put('/vehiculos/' + this.idEditar, datos);
      }

      this.limpiar();
      this.mensaje.set('Vehículo guardado correctamente');
      await this.cargar();

    } catch {
      this.mensaje.set('No se pudo guardar el vehículo. Revisa los datos.');
    }
  }

  editar(v: Vehiculo) {
    this.idEditar = v.id;
    this.marca = v.marca;
    this.modelo = v.modelo;
    this.placas = v.placas;
    this.categoriaId = v.categoria.id;
    this.precioDia = v.precioDia;
    this.estado = v.estado;
  }

  limpiar() {
    this.idEditar = null;
    this.marca = '';
    this.modelo = '';
    this.placas = '';
    this.categoriaId = null;
    this.precioDia = null;
    this.estado = 'DISPONIBLE';
  }
}