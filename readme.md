# API de Reserva de Ventanas de Despacho

Sistema backend para la gestión de ventanas de despacho en un contexto de retail, considerando zonas geográficas, 
fechas disponibles, bloques horarios con costo y control de capacidad bajo concurrencia.

La API expone endpoints REST para consultar disponibilidad y reservar ventanas de despacho, asegurando consistencia 
en escenarios concurrentes.
## Stack tecnológico

- Java 17
- Spring Boot 3
- Spring Data JPA (Hibernate)
- H2 Database (in-memory)
- Maven

## Ejecución local

### Requisitos
- Java 17+

### Pasos

```
# Clonar repositorio
git clone <repo-url>
cd delivery-api

# Ejecutar aplicación
./mvnw spring-boot:run
```

La aplicación se levanta por defecto en:
```
http://localhost:8080
```

## Resumen

- Zone: representa una zona geográfica de despacho.
- DeliverySlot: representa una ventana de despacho con:
  - Fecha y rango horario
  - Capacidad total
  - Cupos reservados
  - Costo asociado
  - Zona geográfica

### Manejo de concurrencia
Para el manejo de concurrencia, la reserva de ventanas se realiza dentro de una transacción utilizando
bloqueo pesimista a nivel de base de datos (SELECT FOR UPDATE), evitando sobre-reservas en escenarios concurrentes.
Esto prioriza consistencia y simplicidad, ya que admite reservas duplicadas, es adecuado para casos de despachos o logistica.

### Frontend
Como complemento opcional, se incluye un frontend simple en Vue 3 que permite:

- Listar zonas geográficas disponibles
- Visualizar fechas y horarios de despacho
- Reservar ventanas respetando capacidad

El frontend consume la API REST y demuestra el flujo de selección y reserva.

### Decisiones de Diseño

Las zonas se representan mediante una entidad independiente (Zone), pero los slots
mantienen una referencia por identificador (zoneId) para simplificar el modelo.

No se implementó capacidad compartida entre zonas en una misma ventana, priorizando
claridad y robustez bajo concurrencia.

El diseño es fácilmente extensible a escenarios más complejos si el negocio lo requiere.

### Formato Estándar de Respuesta
###### Todas las respuestas de la API siguen el siguiente formato:
```
{
"success": true,
"response": {},
"message": "Descripción del resultado"
}
```

### Endpoints principales

#### Obtener zonas disponibles
###### GET /api/zones
```
{
  "success": true,
  "response": [
    {   
        "id": 1, 
        "name": "Santiago Centro" 
    }
  ],
  "message": "Zonas obtenidas correctamente"
}
```

#### Obtener ventanas de despacho por zona
###### GET /api/slots?zoneId=1
```
{
  "success": true,
  "response": [
    {
      "id": 1,
      "startTime": "2026-02-09T09:00:00",
      "endTime": "2026-02-09T11:00:00",
      "capacity": 5,
      "reservedCount": 1,
      "cost": 2000
    }
  ],
  "message": "Slots obtenidos correctamente"
}
```

#### Reservar una ventana de despacho
###### POST /api/slots/reserve
```
Body:
{
  "slotId": 1
}

Respuesta exitosa:
{
  "success": true,
  "response": null,
  "message": "Reserva realizada con éxito"
}


Respuesta cuando la ventana está agotada:
{
  "success": false,
  "response": null,
  "message": "Slot agotado"
}
```
