# Sistema de asistencia escolar con QR — primera versión (Spring Boot)

Primer prototipo del sistema de asistencia que luego evolucionó a **EduCheck**
([`../educheck-java`](../educheck-java) y [`../educheck-django-react`](../educheck-django-react)).

- API REST en Spring Boot con JPA: grados, secciones, estudiantes, códigos QR, turnos, usuarios y asistencias.
- Diagrama entidad-relación (`diagrama_er*.png`, fuente Mermaid/Graphviz) y relaciones documentadas en `relaciones_bd.md`.

```bash
cd backend
export DB_USER=root DB_PASSWORD=tu_password
mvn spring-boot:run
```

**Stack:** Java · Spring Boot · JPA · MySQL
