# Examen-Final-Axity-A09-Blanca-Rojas
Repositorio para examen final del curso de capacitación de Axity 

# Sistema de renta de vehículos

## Descripción

Sistema de renta de vehículos para uso de los empleados de
una empresa. Permite administrar vehículos y clientes, registrar
rentas y devoluciones y consultar reportes.

## Tecnologías utilizadas

- Java 21
- Spring Boot
- Maven
- Angular 22
- Node.js 24
- PostgreSQL 17
- Docker
- JWT
- Git y GitHub
- Visual Studio Code

## Funcionalidades

- Inicio de sesión de empleados.
- Consulta, registro y edición de vehículos.
- Consulta, registro y edición de clientes.
- Registro de rentas.
- Cálculo del costo de una renta.
- Registro de devoluciones.
- Control de disponibilidad y mantenimiento.
- Reportes generales.

## Estructura del proyecto

- backend: aplicación Java y API REST.
- frontend: interfaz de usuario en Angular.
- database: configuración de Docker y scripts SQL.
- docs: diagramas y documentación del sistema.

## Requisitos

Tener instalado Java 21, Node.js 24, Docker Desktop y Git.

## Instalación y ejecución

### 1. Base de datos

Abrir Docker Desktop.

Desde la carpeta principal del proyecto ejecutar:

```powershell
cd database
docker compose up -d
```

Esperar a que PostgreSQL esté funcionando.

La primera vez, en una base de datos vacía, ejecutar los
scripts para crear las tablas e insertar los datos de prueba:

```powershell
Get-Content -Raw schema.sql | docker compose exec -T postgres psql -U postgres -d postgres -v ON_ERROR_STOP=1 --single-transaction

Get-Content -Raw data.sql | docker compose exec -T postgres psql -U postgres -d postgres -v ON_ERROR_STOP=1 --single-transaction
```

Los scripts solamente deben ejecutarse una vez en una base
de datos nueva.

### 2. Backend

Abrir otra terminal desde la carpeta principal:

```powershell
cd backend
.\mvnw.cmd spring-boot:run
```

El backend estará disponible en el puerto 8080.

### 3. Frontend

Abrir otra terminal desde la carpeta principal:

```powershell
cd frontend
npm.cmd ci
npm.cmd start
```

Abrir en el navegador:

http://localhost:4200

### 4. Usuario de prueba

- Número de empleado: EMP001
- Contraseña: Axity123!

Los datos y las credenciales son ficticios y se utilizan
únicamente para esta evaluación local.

## Arquitectura

Se utilizó una arquitectura por capas para separar las
responsabilidades del sistema:

- Controller: recibe las peticiones HTTP.
- Service: contiene la lógica de negocio.
- Repository: realiza las operaciones de base de datos.
- Entity: representa las tablas de la base de datos.
- DTO: recibe los datos necesarios para algunas solicitudes.

Se utiliza inyección de dependencias de Spring Boot y el
patrón Repository para el acceso a los datos.

## Seguridad

El acceso a las operaciones requiere autenticación mediante JWT.

Las contraseñas se almacenan utilizando BCrypt.

El sistema está pensado para ejecutarse localmente y solamente
cuenta con el rol de empleado.

## Pruebas

Para ejecutar las pruebas de Java, desde la carpeta backend:

```powershell
.\mvnw.cmd test
```

Se realizaron tres pruebas unitarias con JUnit y Mockito:

- Cálculo de una renta de tres días.
- Cálculo de una renta del mismo día.
- Validación de fechas incorrectas.

También se ejecutó la prueba inicial de Spring Boot.

Resultado: 4 pruebas ejecutadas, sin fallos ni errores.

## Limitaciones

- La renta inicia el día en que se registra.
- No se manejan reservaciones futuras.
- No se ajusta el costo por devoluciones anticipadas o tardías.
- No se eliminan registros de rentas para conservar el historial.
- El inicio de sesión debe repetirse al recargar la página.
- El sistema está destinado a una demostración local.

## Documentación

Consultar [Diseño del sistema](docs/diseno.md) para ver
los diagramas y pseudocódigos.

## Conclusión

Con este proyecto practiqué la integración de una base de
datos con una API REST y una interfaz web, además del uso de
Docker, Git y las pruebas unitarias.

Utilicé herramientas de inteligencia artificial como apoyo
durante el desarrollo y la resolución de errores.