import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { firstValueFrom } from 'rxjs';

interface RespuestaLogin {
  token: string;
  nombreCompleto: string;
  rol: string;
}

@Injectable({
  providedIn: 'root'
})
export class ApiService {

  private token = '';

  constructor(private http: HttpClient) {}

  async iniciarSesion(numeroEmpleado: string, password: string) {
    const respuesta = await firstValueFrom(
      this.http.post<RespuestaLogin>('/api/auth/login', {
        numeroEmpleado,
        password
      })
    );

    this.token = respuesta.token;
    return respuesta;
  }

  cerrarSesion() {
    this.token = '';
  }

  private get headers() {
    return { Authorization: 'Bearer ' + this.token };
  }

  get<T>(ruta: string) {
    return firstValueFrom(
      this.http.get<T>('/api' + ruta, { headers: this.headers })
    );
  }

  post<T>(ruta: string, datos: object) {
    return firstValueFrom(
      this.http.post<T>('/api' + ruta, datos, { headers: this.headers })
    );
  }

  put<T>(ruta: string, datos: object) {
    return firstValueFrom(
      this.http.put<T>('/api' + ruta, datos, { headers: this.headers })
    );
  }
}