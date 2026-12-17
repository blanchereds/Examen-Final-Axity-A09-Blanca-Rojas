# Diseño del sistema de renta de vehículos

## 1. Descripción

El sistema permite a los empleados de una empresa administrar
vehículos, clientes, rentas y devoluciones.

El cliente acude a la empresa y el empleado utiliza el sistema
para consultar los vehículos disponibles y registrar la renta.

## 2. Requerimientos funcionales

- Inicio de sesión de empleados.
- Consulta y registro de vehículos.
- Actualización del estado de los vehículos.
- Registro y actualización de clientes.
- Registro de rentas y cálculo del costo.
- Registro de devoluciones.
- Consulta de reportes generales.

## 3. Diagrama entidad-relación

```mermaid
erDiagram
    CATEGORIAS ||--o{ VEHICULOS : clasifica
    VEHICULOS ||--o{ RENTAS : participa
    CLIENTES ||--o{ RENTAS : realiza
    EMPLEADOS ||--o{ RENTAS : registra

    CATEGORIAS {
        INTEGER id PK
        VARCHAR nombre UK
    }

    VEHICULOS {
        INTEGER id PK
        VARCHAR marca
        VARCHAR modelo
        VARCHAR placas UK
        INTEGER categoria_id FK
        DECIMAL precio_dia
        VARCHAR estado
    }

    CLIENTES {
        INTEGER id PK
        VARCHAR nombre_completo
        VARCHAR direccion
        DATE fecha_nacimiento
        VARCHAR telefono
    }

    EMPLEADOS {
        INTEGER id PK
        VARCHAR numero_empleado UK
        VARCHAR nombre_completo
        DATE fecha_nacimiento
        VARCHAR telefono
        VARCHAR password_hash
    }

    RENTAS {
        INTEGER id PK
        INTEGER cliente_id FK
        INTEGER vehiculo_id FK
        INTEGER empleado_id FK
        DATE fecha_inicio
        DATE fecha_fin
        DATE fecha_devolucion
        DECIMAL total
        VARCHAR estado
    }
```

Una categoría puede tener varios vehículos.
Un cliente, empleado o vehículo puede estar relacionado con
varias rentas a lo largo del tiempo.

## 4. Diagrama de clases

```mermaid
classDiagram
    class Categoria {
        -Integer id
        -String nombre
    }

    class Vehiculo {
        -Integer id
        -String marca
        -String modelo
        -String placas
        -Categoria categoria
        -BigDecimal precioDia
        -String estado
    }

    class Cliente {
        -Integer id
        -String nombreCompleto
        -String direccion
        -LocalDate fechaNacimiento
        -String telefono
    }

    class Empleado {
        -Integer id
        -String numeroEmpleado
        -String nombreCompleto
        -LocalDate fechaNacimiento
        -String telefono
        -String passwordHash
    }

    class Renta {
        -Integer id
        -Cliente cliente
        -Vehiculo vehiculo
        -Empleado empleado
        -LocalDate fechaInicio
        -LocalDate fechaFin
        -LocalDate fechaDevolucion
        -BigDecimal total
        -String estado
    }

    Vehiculo "0..*" --> "1" Categoria
    Renta "0..*" --> "1" Vehiculo
    Renta "0..*" --> "1" Cliente
    Renta "0..*" --> "1" Empleado
```

El diagrama representa las clases principales del modelo
de datos. Se omiten constructores, getters y setters para
facilitar su lectura.

## 5. Arquitectura del sistema

```mermaid
flowchart TD
    A[Interfaz Angular] --> B[Controladores REST]
    B --> C[Servicios Java]
    C --> D[Repositorios JPA]
    D --> E[Base de datos PostgreSQL]
```

- Controladores: reciben las solicitudes HTTP.
- Servicios: contienen la lógica de negocio.
- Repositorios: permiten consultar y guardar datos.
- Entidades: representan los datos del sistema.
- Angular: proporciona la interfaz para el empleado.

## 6. Diagrama de flujo de una renta

```mermaid
flowchart TD
    A[Inicio] --> B[Iniciar sesion]
    B --> C[Seleccionar cliente y vehiculo]
    C --> D{Vehiculo disponible?}
    D -- No --> E[Rechazar renta]
    E --> C
    D -- Si --> F[Ingresar fecha de finalizacion]
    F --> G{Fecha valida?}
    G -- No --> F
    G -- Si --> H[Calcular costo total]
    H --> I[Registrar renta activa]
    I --> J[Cambiar vehiculo a RENTADO]
    J --> K[Fin]
```

## 7. Pseudocódigo de una renta

```text
INICIO

    Seleccionar cliente
    Seleccionar vehículo

    SI vehículo no está disponible ENTONCES
        Mostrar error
    SINO
        Obtener fecha de inicio y fecha de finalización

        SI fecha de finalización es inválida ENTONCES
            Mostrar error
        SINO
            Calcular número de días
            Considerar como mínimo un día
            Total = número de días * precio por día

            Registrar renta
            Establecer renta como ACTIVA
            Cambiar vehículo a RENTADO
        FIN SI

    FIN SI

FIN
```

## 8. Pseudocódigo de devolución

```text
INICIO

    Seleccionar renta

    SI renta está ACTIVA ENTONCES
        Registrar fecha de devolución
        Cambiar renta a FINALIZADA

        SEGÚN condición del vehículo
            Cambiar estado a DISPONIBLE
            O cambiar estado a MANTENIMIENTO
        FIN SEGÚN
    SINO
        Mostrar error
    FIN SI

FIN
```