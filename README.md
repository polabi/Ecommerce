# Ecommerce Monorepo (Nx + Angular + Spring Boot)

Monorepo con Angular (Nx) para el frontend y Spring Boot para el backend.
Base de datos vía Docker Compose.

# Requisitos

Docker y Docker Compose

JDK 21

Node.js 20+ y npm 10+

# Arranque rápido (sin scripts)

Base de datos 
"docker compose up -d db"    

Backend (Spring Boot)
# Linux/Mac
./mvnw spring-boot:run
# Windows
.\mvnw.cmd spring-boot:run

Frontend (Nx / Angular)
npm ci
npx nx serve ecom-fronted

URLs por defecto

Frontend: http://localhost:4200

Backend: http://localhost:8080

# Estructura del proyecto resumen

apps/
  ecom-fronted/           # Frontend Angular (Nx)
  ecom-backend/           # Backend Spring Boot
compose.yaml              # Servicios (db, etc.)
nx.json                   # Configuración Nx
package.json              # Scripts y deps Node
