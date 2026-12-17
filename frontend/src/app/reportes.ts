import { Component, signal } from '@angular/core';
import { ApiService } from './api.service';
import { Reporte } from './modelos';

@Component({
  selector: 'app-reportes',
  templateUrl: './reportes.html'
})
export class Reportes {

  reporte = signal<Reporte | null>(null);
  mensaje = signal('');

  constructor(private api: ApiService) {}

  async ngOnInit() {
    try {
      this.reporte.set(
        await this.api.get<Reporte>('/reportes')
      );
    } catch {
      this.mensaje.set('No se pudo cargar el reporte');
    }
  }
}