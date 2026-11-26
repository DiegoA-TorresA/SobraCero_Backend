# ⚙️ SobraCero — Backend Oficial (API REST)

> **Marketplace de rescate de alimentos**: API REST en **Spring Boot 4**, **Java 17+ / 21**, **PostgreSQL**, **Flyway**, **JWT** y **Swagger/OpenAPI**, desplegada en **Render** con Docker.

* 📘 **Swagger UI (Producción en Render):** [https://sobracero-backend.onrender.com/swagger-ui/index.html](https://sobracero-backend.onrender.com/swagger-ui/index.html)
* 💚 **Estado de salud (Actuator):** [https://sobracero-backend.onrender.com/actuator/health](https://sobracero-backend.onrender.com/actuator/health)
* 🌱 **Repositorio del Frontend (Angular 22):** [DiegoA-TorresA/SobraCero_Frontend](https://github.com/DiegoA-TorresA/SobraCero_Frontend)
* 🌐 **Aplicación Web en vivo (GitHub Pages):** [https://diegoa-torresa.github.io/SobraCero_Frontend/](https://diegoa-torresa.github.io/SobraCero_Frontend/)

---

## 📁 Estructura del Repositorio

```text
SobraCero_Backend/
├── sobracero-backend/          # Proyecto Spring Boot (Root Directory configurado en Render)
│   ├── src/main/java/          # Módulos: autenticacion, comercios, ofertas, reservas, donaciones, organizaciones, impacto, prediccion, notificaciones
│   ├── src/main/resources/     # Perfiles application.yml (dev / prod) y migraciones Flyway (V1__esquema_inicial.sql)
│   ├── src/test/java/          # Pruebas de integración y LocalEmbeddedApplication (PostgreSQL embebido)
│   ├── Dockerfile              # Build multi-stage con Java 21 para Render
│   ├── entrypoint.sh           # Inicialización de perfil prod y formato JDBC para Render
│   └── pom.xml                 # Dependencias Maven (compatible con Java 17 y 21)
└── README.md
```

---

## 🚀 Módulos Implementados

| Módulo | Historias de Usuario |
|---|---|
| Autenticación JWT y roles (`CONSUMIDOR`, `COMERCIO`, `ORGANIZACION`, `ADMINISTRADOR`) | US18 |
| Ofertas con ventana de recojo y búsqueda geolocalizada (Haversine) | US02, US03, US06, US07 |
| Reservas, pasarela de pago (sandbox), código único y canje | US08, US09 |
| Recordatorios y expiración automática de reservas (tareas programadas) | US10 |
| Derivación automática a donación, aceptar/rechazar y entrega con código | US04, US11, US12, US14 |
| Registro de donaciones recibidas (Ley 30498) | US13 |
| Validación de comercios/organizaciones y calificación SUNAT | US18, US19 |
| Métricas de impacto ambiental, reporte CSV y distintivo | US05, US16, US17, US20 |
| Predicción de excedentes por categoría (Plan Premium) | US01, US15 |
| Notificaciones in-app | US10, US11 |

---

## 💻 Ejecución en Local

### Requisitos
* **Java 17** o **Java 21** instalado.

### Opción A — Sin instalar PostgreSQL (Recomendada)
Levanta automáticamente un PostgreSQL embebido con migraciones Flyway y datos de demostración:
```bash
cd sobracero-backend
./mvnw test-compile "exec:java" "-Dexec.mainClass=pe.upc.sobracero.LocalEmbeddedApplication" "-Dexec.classpathScope=test"
```

### Opción B — Con PostgreSQL local (`localhost:5432/sobracero`)
```bash
cd sobracero-backend
./mvnw spring-boot:run
```

* API disponible en: `http://localhost:8080`
* Swagger local: `http://localhost:8080/swagger-ui/index.html`

---

## 🔑 Credenciales Demo (Perfil `dev` y `SEED_DEMO=true`)

| Rol | Correo | Contraseña |
|---|---|---|
| Administrador | `admin@sobracero.pe` | `Admin1234` |
| Consumidor | `consumidor@demo.pe` | `Demo1234` |
| Comercio (Premium) | `comercio1@demo.pe` | `Demo1234` |
| Organización Social | `ong1@demo.pe` | `Demo1234` |
