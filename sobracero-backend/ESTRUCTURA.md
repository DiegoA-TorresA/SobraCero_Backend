# Estructura del backend

Reorganización por capas. **No cambia ningún endpoint, permiso, mensaje ni tabla**: solo se movieron clases de carpeta y se renombraron 5.

```
src/main/java/pe/upc/sobracero/
├── SobraceroBackendApplication.java
├── entities/     Comercio, Donacion, Notificacion, Oferta, OrganizacionSocial, Reserva, EstadoCuenta
├── dto/          Records de entrada/salida (antes estaban anidados en controllers y services)
├── repository/   ComercioRepository, DonacionRepository, NotificacionRepository, OfertaRepository,
│                 OrganizacionSocialRepository, ReservaRepository
├── services/     CicloVidaJob, CicloVidaService, DonacionService, ImpactoService, NotificacionService,
│                 PrediccionService, ReservaService, PasarelaPago(+Simulada), GeneradorCodigo, Geo, ExcepcionApi
├── controller/   Comercio, Donacion, Impacto, Notificacion, Oferta, Organizacion, Prediccion, Reserva
│                 + ManejadorExcepciones
├── security/     WebSecurityConfig, AuthController, AutenticacionService, User, Role,
│                 UserRepository, RoleRepository, UsuarioActual
└── config/       AppConfig, OpenApiConfig, SembradorAdmin, SembradorDatosDemo
```

| Antes | Ahora |
| --- | --- |
| `config.SeguridadConfig` | `security.WebSecurityConfig` |
| `autenticacion.AutenticacionController` | `security.AuthController` |
| `usuarios.Usuario` | `security.User` (sigue siendo la tabla `usuario`) |
| `usuarios.UsuarioRepository` | `security.UserRepository` |
| `comun.Rol` | `security.Role` (enum, sin tabla) |
| — | `security.RoleRepository` (catálogo de roles en memoria) |
| `XController.AlgoRequest`, `XService.AlgoVista` | `dto.AlgoRequest`, `dto.AlgoVista` |

Los JSON de las respuestas no cambian: los records conservan los mismos campos.
La seguridad sigue usando el Resource Server JWT de Spring; no se agregaron filtros propios.
