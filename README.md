# 🏦 Proyecto Core Bancario - Backend con Spring Boot

**Desarrollado por:**  
María Isabel Álvarez Pérez  
Tecnología en Análisis y Desarrollo de Software - SENA  
2025

---

## 🚀 Descripción del Proyecto

El **Core Bancario** es una aplicación backend desarrollada en **Java 17 con Spring Boot 3**, que simula las operaciones principales de un sistema bancario:

- Registro y gestión de usuarios (clientes)
- Creación y administración de cuentas bancarias
- Realización de transacciones (depósitos, retiros y transferencias)

El sistema implementa principios **SOLID**, **patrones de diseño** y un robusto manejo de errores mediante `GlobalExceptionHandler`.

---

## 🧩 Arquitectura del Proyecto

El proyecto sigue la arquitectura multicapa tradicional:

com.banco.gestorbancario
├── controlador # Endpoints REST (Usuarios, Cuentas, Transacciones)
├── dto # Objetos de transferencia de datos (Request/Response)
├── entidad # Entidades JPA mapeadas a tablas H2
├── excepcion # Manejo global de excepciones
├── mapper # Conversión entre Entidades y DTOs
├── repositorio # Repositorios JPA
├── servicio # Interfaces y clases de lógica de negocio
└── test # Pruebas unitarias (Servicio y Controlador)

yaml
Copiar código

---

## ⚙️ Tecnologías Utilizadas

| Componente | Tecnología |
|-------------|-------------|
| Lenguaje | Java 17 |
| Framework | Spring Boot 3.4 |
| Persistencia | Spring Data JPA / H2 Database |
| Pruebas | JUnit 5 / Mockito |
| Control de versiones | Git + GitHub |
| Cliente API | Postman |

---

## 🔗 Endpoints Principales

### 👤 Usuarios (`/usuarios`)

| Método | Endpoint | Descripción |
|--------|-----------|-------------|
| `POST` | `/usuarios` | Crear nuevo usuario |
| `GET` | `/usuarios` | Listar todos los usuarios |
| `GET` | `/usuarios/{id}` | Obtener usuario por ID |
| `PUT` | `/usuarios/{id}` | Editar usuario existente |
| `DELETE` | `/usuarios/{id}` | Eliminar usuario (si no tiene cuentas activas) |

---

### 💳 Cuentas (`/cuentas`)

| Método | Endpoint | Descripción |
|--------|-----------|-------------|
| `POST` | `/cuentas/usuario/{usuarioId}` | Crear cuenta asociada a un usuario |
| `GET` | `/cuentas` | Listar todas las cuentas |
| `GET` | `/cuentas/{id}` | Obtener cuenta por ID |
| `DELETE` | `/cuentas/{id}` | Eliminar cuenta (solo si no tiene transacciones asociadas) |

---

### 💰 Transacciones (`/transacciones`)

| Método | Endpoint | Descripción |
|--------|-----------|-------------|
| `POST` | `/transacciones/deposito/{cuentaId}?monto={valor}` | Realizar depósito |
| `POST` | `/transacciones/retiro/{cuentaId}?monto={valor}` | Realizar retiro |
| `POST` | `/transacciones/transferencia/{origenId}/{destinoId}?monto={valor}` | Realizar transferencia entre cuentas |
| `GET` | `/transacciones` | Listar todas las transacciones |
| `GET` | `/transacciones/{id}` | Consultar transacción por ID |

---

## 🧠 Reglas de Negocio

- **El saldo no se edita directamente.**  
  Solo se modifica mediante **transacciones** (depósito, retiro, transferencia).

- **Las transacciones no se eliminan.**  
  Si hay errores operativos, se corrigen mediante una nueva transacción de ajuste.

- **No se pueden eliminar cuentas con movimientos.**  
  El sistema responde con **409 Conflict** si la cuenta tiene transacciones asociadas.

- **Validación de datos:**  
  Los controladores gestionan errores por:
  - Datos inválidos (`400 Bad Request`)
  - Recurso inexistente (`404 Not Found`)
  - Duplicidad (`409 Conflict`)
  - Conflictos operativos (`409 Conflict`)

---

## 🧪 Pruebas Unitarias

- **Ubicación:** `src/test/java/com/banco/gestorbancario/`
- **Tipos de pruebas:**
  - `Servicio`: validan la lógica de negocio (depósitos, retiros, etc.)
  - `Controlador`: validan los endpoints y respuestas HTTP

Ejemplo:
CuentaServicioImplTest.java
TransaccionServicioImplTest.java
UsuarioControladorTest.java

yaml
Copiar código

---

## 🧱 Principios SOLID aplicados

- **S (Single Responsibility):**  
  Cada clase tiene una única responsabilidad (ejemplo: `CuentaServicioImpl` gestiona lógica de cuentas).

- **O (Open/Closed):**  
  Las clases están abiertas a extensión pero cerradas a modificación; ejemplo: validaciones adicionales pueden agregarse extendiendo servicios.

- **L (Liskov Substitution):**  
  Las implementaciones (`Impl`) sustituyen correctamente sus interfaces (`IUsuarioServicio`, `ICuentaServicio`, etc.).

- **I (Interface Segregation):**  
  Las interfaces se diseñaron específicas por entidad.

- **D (Dependency Inversion):**  
  Los controladores dependen de las interfaces de servicio, no de implementaciones concretas.

---

## 🧩 Patrones de Diseño Utilizados

| Patrón | Aplicación |
|---------|-------------|
| **DTO (Data Transfer Object)** | Evita exponer directamente las entidades JPA |
| **Mapper** | Facilita la conversión entre entidades y DTOs |
| **Repository Pattern** | Separa la lógica de acceso a datos usando Spring Data JPA |
| **Service Layer Pattern** | Encapsula la lógica de negocio y mejora mantenibilidad |

---

## 🧰 Ejecución del Proyecto

### ▶️ Desde IntelliJ o terminal:

```bash
mvn clean install
mvn spring-boot:run
💾 Consola H2:
makefile
Copiar código
http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:testdb
User: sa
Password: (vacío)
🌐 API Base:
arduino
Copiar código
http://localhost:8080
🧾 Ejemplo de flujo funcional
Crear dos usuarios (Ana y Pedro)

Crear cuentas asociadas a cada usuario

Realizar un depósito, un retiro y una transferencia

Listar transacciones

Validar que las cuentas reflejan correctamente los nuevos saldos

Intentar eliminar una cuenta con transacciones → debe arrojar 409 Conflict

👩‍💻 Autora
María Isabel Álvarez Pérez
Aprendiz SOFKA OPRN • CoE Desarrollo y Arquitectura-SOFKA
Estudiante en etapa productiva -Tecnóloga en Análisis y Desarrollo de Software (SENA)
📧 mariaalvarez-cloud