export interface Categoria {
  id: number;
  nombre: string;
}

export interface Vehiculo {
  id: number;
  marca: string;
  modelo: string;
  placas: string;
  categoria: Categoria;
  precioDia: number;
  estado: string;
}

export interface Cliente {
  id: number;
  nombreCompleto: string;
  direccion: string;
  fechaNacimiento: string;
  telefono: string;
}

export interface Renta {
  id: number;
  cliente: Cliente;
  vehiculo: Vehiculo;
  empleado: {
    nombreCompleto: string;
  };
  fechaInicio: string;
  fechaFin: string;
  fechaDevolucion: string | null;
  total: number;
  estado: string;
}

export interface Reporte {
  totalRentas: number;
  rentasActivas: number;
  rentasFinalizadas: number;
  totalVehiculos: number;
  vehiculosDisponibles: number;
}