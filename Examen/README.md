# Sistema Bancario - Microservicios

Este proyecto implementa un sistema bancario distribuido usando microservicios con Spring Boot, RabbitMQ y MySQL.

## Arquitectura

El sistema está compuesto por tres microservicios:

1. **cajero-ms** (Puerto 8082): Maneja las operaciones de cajero automático
2. **cuenta-ms** (Puerto 8083): Gestiona las cuentas bancarias y operaciones
3. **sms-ms** (Puerto 8097): Procesa notificaciones SMS

## Servicios de Infraestructura

- **MySQL** (Puerto 3306): Base de datos para almacenar cuentas
- **RabbitMQ** (Puerto 5672/15672): Sistema de mensajería para comunicación entre servicios

## Requisitos Previos

- Java 21
- Maven
- Docker y Docker Compose

## Instalación y Ejecución

### 1. Levantar los servicios de infraestructura

```bash
cd Examen
docker-compose up -d
```

Esto levantará MySQL y RabbitMQ con las configuraciones necesarias.

### 2. Verificar que los servicios estén corriendo

```bash
docker-compose ps
```

Deberías ver:
- banco-mysql corriendo en puerto 3306
- banco-rabbitmq corriendo en puertos 5672 y 15672

### 3. Compilar y ejecutar los microservicios

Abre tres terminales diferentes:

**Terminal 1 - Cuenta Service:**
```bash
cd Cuenta
./mvnw.cmd spring-boot:run
```

**Terminal 2 - Cajero Service:**
```bash
cd cajero-ms
./mvnw.cmd spring-boot:run
```

**Terminal 3 - SMS Service:**
```bash
cd sms-ms
./mvnw.cmd spring-boot:run
```

## Endpoints Disponibles

### Cajero Service (http://localhost:8082)

- `POST /api/cajero/operar` - Realizar operaciones (retiro/depósito)
- `GET /api/cajero/saldo/{cuentaId}` - Consultar saldo

### Cuenta Service (http://localhost:8083)

- `POST /api/cuentas` - Procesar operaciones
- `GET /api/cuentas/{cuentaId}` - Obtener saldo de cuenta

## Ejemplos de Uso

### Realizar un depósito

```bash
curl -X POST http://localhost:8082/api/cajero/operar \
  -H "Content-Type: application/json" \
  -d '{
    "numeroCuenta": "1",
    "tipoOperacion": "DEPOSITO",
    "monto": 500.00
  }'
```

### Realizar un retiro

```bash
curl -X POST http://localhost:8082/api/cajero/operar \
  -H "Content-Type: application/json" \
  -d '{
    "numeroCuenta": "1",
    "tipoOperacion": "RETIRO",
    "monto": 100.00
  }'
```

### Consultar saldo

```bash
curl http://localhost:8082/api/cajero/saldo/1
```

## Cuentas de Prueba

El sistema viene preconfigurado con las siguientes cuentas:

| ID | Titular | Saldo Inicial | Teléfono |
|----|---------|---------------|----------|
| 1 | Juan Pérez | $1,500.00 | 555-0101 |
| 2 | María García | $2,500.00 | 555-0102 |
| 3 | Carlos López | $1,000.00 | 555-0103 |
| 4 | Ana Martínez | $3,000.00 | 555-0104 |
| 5 | Pedro Rodríguez | $750.00 | 555-0105 |

## Monitoreo

### RabbitMQ Management UI
Accede a http://localhost:15672 con las credenciales:
- Usuario: guest
- Contraseña: guest

### Logs
Cada microservicio genera logs detallados que puedes monitorear en las terminales donde los ejecutaste.

## Flujo de Operaciones

1. **Operación solicitada**: El cliente hace una petición al cajero-ms
2. **Validación**: El cajero-ms consulta al cuenta-ms para validar y procesar la operación
3. **Actualización**: El cuenta-ms actualiza el saldo en la base de datos
4. **Notificación**: Se envía un mensaje a RabbitMQ con los detalles de la operación
5. **SMS**: El sms-ms recibe el mensaje y simula el envío de notificación SMS

## Solución de Problemas

### Puerto en uso
Si algún puerto está ocupado, puedes cambiar los puertos en los archivos `application.yml` de cada servicio.

### Error de conexión a MySQL
Asegúrate de que Docker esté corriendo y que el contenedor de MySQL esté activo:
```bash
docker-compose logs mysql
```

### Error de conexión a RabbitMQ
Verifica que RabbitMQ esté corriendo:
```bash
docker-compose logs rabbitmq
```

## Estructura del Proyecto

```
Examen/
├── cajero-ms/          # Microservicio de Cajero
├── Cuenta/             # Microservicio de Cuentas
├── sms-ms/             # Microservicio de SMS
├── docker-compose.yml  # Configuración de Docker
├── database_setup.sql  # Script de inicialización de BD
└── README.md           # Este archivo
```

