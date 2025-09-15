# MindBridge CRUD API

API REST completa para el sistema de gestión de psicólogos de MindBridge, desarrollada con Spring Boot y Java 17.

## Características

- ✅ CRUD completo para psicólogos
- ✅ Gestión de ciudades, modalidades, especialidades y condiciones
- ✅ Búsqueda avanzada con filtros múltiples
- ✅ API REST con respuestas JSON estructuradas
- ✅ Manejo de errores global
- ✅ Configuración CORS
- ✅ Validación de datos
- ✅ Documentación de endpoints

## Tecnologías Utilizadas

- **Java 17**
- **Spring Boot 3.5.5**
- **Spring Data JPA**
- **MySQL**
- **Lombok**
- **Maven**

## Configuración de la Base de Datos

1. Asegúrate de tener MySQL instalado y ejecutándose
2. Crea la base de datos `mindbridge`
3. Ejecuta el script SQL proporcionado en `mindbridge.sql`
4. Configura las credenciales en `application.properties`

## Configuración del Proyecto

### application.properties
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/mindbridge?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=tu_password
```

## Ejecución

1. Clona el repositorio
2. Configura la base de datos
3. Ejecuta el proyecto:
```bash
mvn spring-boot:run
```

La API estará disponible en: `http://localhost:8080/api`

## Endpoints Disponibles

### Psicólogos
- `GET /api/psicologos` - Obtener todos los psicólogos
- `GET /api/psicologos/{id}` - Obtener psicólogo por ID
- `POST /api/psicologos` - Crear nuevo psicólogo
- `PUT /api/psicologos/{id}` - Actualizar psicólogo
- `DELETE /api/psicologos/{id}` - Eliminar psicólogo
- `GET /api/psicologos/search` - Buscar psicólogos con filtros
- `GET /api/psicologos/search/name?nombre=nombre` - Buscar por nombre

### Ciudades
- `GET /api/ciudades` - Obtener todas las ciudades
- `GET /api/ciudades/{id}` - Obtener ciudad por ID
- `POST /api/ciudades` - Crear nueva ciudad
- `PUT /api/ciudades/{id}` - Actualizar ciudad
- `DELETE /api/ciudades/{id}` - Eliminar ciudad
- `GET /api/ciudades/search?nombre=nombre` - Buscar por nombre

### Modalidades
- `GET /api/modalidades` - Obtener todas las modalidades
- `GET /api/modalidades/{id}` - Obtener modalidad por ID
- `POST /api/modalidades` - Crear nueva modalidad
- `PUT /api/modalidades/{id}` - Actualizar modalidad
- `DELETE /api/modalidades/{id}` - Eliminar modalidad
- `GET /api/modalidades/search?nombre=nombre` - Buscar por nombre

### Especialidades
- `GET /api/especialidades` - Obtener todas las especialidades
- `GET /api/especialidades/{id}` - Obtener especialidad por ID
- `POST /api/especialidades` - Crear nueva especialidad
- `PUT /api/especialidades/{id}` - Actualizar especialidad
- `DELETE /api/especialidades/{id}` - Eliminar especialidad
- `GET /api/especialidades/search?nombre=nombre` - Buscar por nombre

### Condiciones
- `GET /api/condiciones` - Obtener todas las condiciones
- `GET /api/condiciones/{id}` - Obtener condición por ID
- `POST /api/condiciones` - Crear nueva condición
- `PUT /api/condiciones/{id}` - Actualizar condición
- `DELETE /api/condiciones/{id}` - Eliminar condición
- `GET /api/condiciones/search?nombre=nombre` - Buscar por nombre

### Servicios
- `GET /api/servicios` - Obtener todos los servicios
- `GET /api/servicios/{id}` - Obtener servicio por ID
- `GET /api/servicios/search` - Buscar servicios con filtros
- `GET /api/servicios/search/name?nombre=nombre` - Buscar por nombre
- `GET /api/servicios/gratuitos` - Obtener servicios gratuitos
- `GET /api/servicios/ciudad/{idCiudad}` - Obtener servicios por ciudad
- `GET /api/servicios/modalidad/{idModalidad}` - Obtener servicios por modalidad

### Filtros
- `GET /api/filtros` - Obtener todos los filtros disponibles
- `GET /api/filtros/ciudades` - Obtener solo ciudades
- `GET /api/filtros/modalidades` - Obtener solo modalidades
- `GET /api/filtros/especialidades` - Obtener solo especialidades
- `GET /api/filtros/condiciones` - Obtener solo condiciones

## Ejemplos de Uso

### Crear un Psicólogo
```json
POST /api/psicologos
{
    "imagen": "imagen.jpg",
    "nombrePsicologo": "Dr. Juan Pérez",
    "idCiudad": 1,
    "idModalidad": 2,
    "costoPsicologo": 80000.00,
    "idEspecialidad": 2,
    "numeroPsicologo": "3001234567",
    "correoPsicologo": "juan.perez@email.com",
    "idOtrasCond": 1,
    "tarjetaPsicologo": "1234567",
    "tarjetaEntidad": "Colegio Colombiano de Psicólogos",
    "horarioPsicologo": "Lunes a Viernes de 8:00 AM a 6:00 PM",
    "especialidadesIds": [2, 4],
    "condicionesIds": [1, 3]
}
```

### Buscar Psicólogos con Filtros
```
GET /api/psicologos/search?idCiudad=1&idModalidad=2&costoMin=50000&costoMax=100000
```

## Estructura de Respuesta

Todas las respuestas siguen el formato:
```json
{
    "success": true,
    "message": "Operación exitosa",
    "data": { ... },
    "statusCode": 200
}
```

## Manejo de Errores

Los errores se manejan globalmente y devuelven respuestas estructuradas:
```json
{
    "success": false,
    "message": "Error específico",
    "data": null,
    "statusCode": 400
}
```

## Desarrollo

### Estructura del Proyecto
```
src/main/java/com/example/crudMindbridge/
├── config/          # Configuraciones (CORS, Exception Handler)
├── controller/      # Controladores REST
├── dto/            # Data Transfer Objects
├── entities/       # Entidades JPA
├── repository/     # Repositorios JPA
└── service/        # Lógica de negocio
```

### Próximas Mejoras
- [ ] Autenticación y autorización
- [ ] Validación de datos con Bean Validation
- [ ] Paginación en las consultas
- [ ] Documentación con Swagger/OpenAPI
- [ ] Tests unitarios y de integración
- [ ] Logging estructurado
- [ ] Cache con Redis
- [ ] Rate limiting

## Contribución

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## Licencia

Este proyecto está bajo la Licencia MIT - ver el archivo [LICENSE](LICENSE) para detalles.
