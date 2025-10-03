# 🏦 Gestor Bancario — Java Spring Boot

Proyecto de core bancario con **Java 17 + Spring Boot 3** y **H2**.  
Permite gestionar **Usuarios, Cuentas** y **Transacciones** (Depósito, Retiro, Transferencia) con persistencia y manejo de errores centralizado.

---

## 🚀 Ejecución

```bash
mvn clean install
mvn spring-boot:run
App: http://localhost:8080
H2 Console: http://localhost:8080/h2-console
JDBC URL (por defecto): jdbc:h2:file:./data/gestor-bancario
User: SA • Password: (vacío)

📡 Endpoints principales
Usuarios (/usuarios)
POST /usuarios — Crear

GET /usuarios — Listar

GET /usuarios/{id} — Obtener por ID

PUT /usuarios/{id} — Editar

DELETE /usuarios/{id} — Eliminar

Cuentas (/cuentas)
POST /cuentas/usuario/{usuarioId} — Crear cuenta de un usuario

GET /cuentas — Listar

GET /cuentas/{id} — Obtener por ID

PUT /cuentas/{id} — Editar

DELETE /cuentas/{id} — Eliminar

Transacciones (/transacciones)
POST /transacciones/deposito/{cuentaId}?monto=100

POST /transacciones/retiro/{cuentaId}?monto=50

POST /transacciones/transferencia?cuentaOrigenId=1&cuentaDestinoId=2&monto=200

GET /transacciones — Historial

🧱 Modelo (entidades)
Usuario: id, nombre, correo (único), teléfono

CuentaBancaria: id, númeroCuenta (único), saldo, usuario

Transaccion: id, tipo (DEPÓSITO/RETIRO/TRANSFERENCIA), monto, fecha, cuentaOrigen, cuentaDestino

Relaciones:

Usuario 1..N Cuentas

Cuenta N.. Transacciones (origen/destino)

🧪 Pruebas
bash
Copiar código
mvn test
Incluye pruebas de servicios y controladores, con casos exitosos y de error.

🧰 Tech Stack
Java 17 · Spring Boot 3 · Spring Data JPA · Hibernate · H2 · Maven · JUnit 5 · Mockito · Postman

🧭 Arquitectura por paquetes
controlador/ — Endpoints REST

servicio/ (+ impl/) — Lógica de negocio

repositorio/ — Acceso a datos (Spring Data JPA)

entidad/ — JPA Entities

dto/ (request/response) — Transferencia de datos

mapper/ — Conversión Entidad ↔ DTO

excepcion/ — Manejo global de errores

🧠 Principios y patrones
SOLID: SRP, OCP, LSP, ISP, DIP aplicados en capas.
Patrones: Repository (JPA), DTO, (Singleton por beans de Spring).

👩‍💻 Autora
María Isabel Álvarez Pérez