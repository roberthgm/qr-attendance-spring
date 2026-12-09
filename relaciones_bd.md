# Relaciones de la base de datos `asistencia_bd`

```mermaid
erDiagram
    GRADOS ||--o{ SECCIONES : "tiene"
    SECCIONES ||--o{ ESTUDIANTES : "tiene"
    ESTUDIANTES ||--|| QR : "tiene"
    ESTUDIANTES ||--o{ ASISTENCIAS : "registra"
    TURNOS ||--o{ ASISTENCIAS : "aparece"
    USUARIOS ||--o{ ASISTENCIAS : "registra"

    GRADOS {
        int id_grado PK
        varchar codigo
        varchar numero
        varchar nombre
    }
    SECCIONES {
        int id_seccion PK
        varchar codigo
        varchar nombre
        int id_grado FK
    }
    ESTUDIANTES {
        int id_estudiante PK
        char dni
        varchar nombres
        varchar apellidos
        varchar telefono_apoderado
        varchar estado
        int id_seccion FK
        varchar grupo
    }
    QR {
        int id_qr PK
        varchar codigo
        int id_estudiante FK
        varchar estado
    }
    USUARIOS {
        int id_usuario PK
        varchar usuario
        varchar contrasena
        varchar rol
        varchar estado
    }
    TURNOS {
        int id_turno PK
        varchar codigo
        varchar nombre
        time horario_ingreso
    }
    ASISTENCIAS {
        int id_asistencia PK
        date fecha
        time hora
        int id_turno FK
        int id_estudiante FK
        int id_usuario FK
        varchar tipo_registro
    }
```

## Notas
- `Porcentaje de asistencia` no se almacena: se calcula a partir de `asistencias`, `estudiantes`, `grados` y `secciones`.
- `estudiantes.id_seccion` y `secciones.id_grado` son opcionales para soportar academias sin grados/secciones.
- Restricción: no se duplica asistencia por `(id_estudiante, id_turno, fecha)`.
