# Ecommerce Monorepo (Nx + Angular + Spring Boot)

Este proyecto es un monorepo que implementa una aplicación de e-commerce moderna utilizando:
- **Frontend**: Angular con Nx para gestión de monorepo
- **Backend**: Spring Boot con arquitectura hexagonal
- **Base de datos**: PostgreSQL vía Docker Compose
- **Estilos**: Tailwind CSS + DaisyUI

## 🏗️ Arquitectura del Proyecto

```
ecommerce/
├── apps/
│   ├── ecom-frontend/          # Angular App (Puerto 4200)
│   │   ├── src/app/shared/     # Componentes compartidos
│   │   └── src/styles.scss     # Estilos globales Tailwind
│   └── ecom-backend/           # Spring Boot API (Puerto 8080)
│       ├── src/main/java/      # Código fuente Java
│       └── src/main/resources/ # Configuraciones y migraciones DB
├── compose.yaml                # Docker Compose para PostgreSQL
└── nx.json                     # Configuración Nx workspace
```

### Tecnologías Utilizadas

**Frontend:**
- Angular 20.3+ con SSR
- Nx Monorepo
- Tailwind CSS + DaisyUI
- FontAwesome Icons
- TypeScript

**Backend:**
- Spring Boot 3.5.6
- Java 21
- PostgreSQL
- Liquibase (migraciones DB)
- Maven

## 📋 Requisitos

- **Docker** y **Docker Compose** (para base de datos)
- **JDK 21** (para backend Spring Boot)
- **Node.js 20+** y **npm 10+** (para frontend Angular)

## 🚀 Arranque Rápido

### 1. Configurar Base de Datos
```bash
# Iniciar PostgreSQL en Docker
docker compose up -d db
```

### 2. Ejecutar Backend (Spring Boot)
```bash
cd apps/ecom-backend

# Linux/Mac
./mvnw spring-boot:run

# Windows
.\mvnw.cmd spring-boot:run
```

### 3. Ejecutar Frontend (Angular + Nx)
```bash
# Desde la raíz del proyecto
npm ci
npx nx serve ecom-fronted
```

### 4. URLs de Desarrollo

| Servicio | URL | Descripción |
|----------|-----|-------------|
| Frontend | http://localhost:4200 | Aplicación Angular |
| Backend API | http://localhost:8080 | REST API Spring Boot |
| Base de datos | localhost:5432 | PostgreSQL (solo acceso local) |

## 🔧 Scripts Útiles

```bash
# Instalar dependencias
npm ci

# Ejecutar frontend en modo desarrollo
npx nx serve ecom-fronted

# Construir frontend para producción  
npx nx build ecom-fronted

# Ejecutar tests del frontend
npx nx test ecom-fronted

# Linting del código
npx nx lint ecom-fronted
```

## 📁 Estructura Detallada del Proyecto

```
ecommerce/
├── apps/
│   ├── ecom-fronted/                    # 🎨 Frontend Angular
│   │   ├── src/app/
│   │   │   ├── shared/layout/           # Componentes de layout
│   │   │   │   ├── navbar/              # Barra de navegación
│   │   │   │   └── footer/              # Pie de página
│   │   │   ├── app.routes.ts           # Configuración de rutas
│   │   │   └── app.config.ts           # Configuración de la app
│   │   ├── tailwind.config.js          # Configuración Tailwind CSS
│   │   └── project.json                # Configuración Nx para frontend
│   │
│   └── ecom-backend/                    # ⚙️ Backend Spring Boot
│       ├── src/main/java/fr/codecake/ecom/
│       │   ├── DemoApplication.java     # Clase principal Spring Boot
│       │   ├── order/domain/           # Dominio de órdenes
│       │   ├── shared/                 # Código compartido
│       │   │   ├── authentication/     # Sistema de autenticación
│       │   │   ├── error/              # Manejo de errores
│       │   │   └── jpa/                # Configuración JPA
│       │   └── wire/                   # Configuraciones externas
│       │       ├── postgresql/         # Config PostgreSQL
│       │       └── security/           # Configuración de seguridad
│       ├── src/main/resources/
│       │   ├── application*.yml        # Configuraciones por entorno
│       │   └── db/changelog/           # Migraciones Liquibase
│       └── pom.xml                     # Dependencias Maven
│
├── compose.yaml                        # 🐳 Docker Compose (PostgreSQL)
├── nx.json                            # ⚡ Configuración Nx workspace
├── package.json                       # 📦 Dependencias Node.js
└── README.md                          # 📖 Este archivo
```

## 🔌 Tecnologías y Patrones

### Backend (Spring Boot)
- **Arquitectura Hexagonal**: Separación clara entre dominio, aplicación e infraestructura
- **Liquibase**: Control de versiones de base de datos
- **Spring Security**: Autenticación y autorización
- **JPA/Hibernate**: ORM para PostgreSQL

### Frontend (Angular + Nx)
- **Nx Monorepo**: Gestión eficiente de proyectos múltiples
- **Angular SSR**: Server-Side Rendering habilitado
- **Component Architecture**: Estructura modular con componentes reutilizables
- **Tailwind + DaisyUI**: Sistema de diseño utilitario

## 🛠️ Desarrollo

### Agregar Nuevas Funcionalidades

1. **Backend**: Crear nuevos dominios en `apps/ecom-backend/src/main/java/fr/codecake/ecom/`
2. **Frontend**: Agregar componentes en `apps/ecom-fronted/src/app/`
3. **Base de datos**: Crear nuevas migraciones en `apps/ecom-backend/src/main/resources/db/changelog/`

### Convenciones de Código

- **Backend**: Seguir principios de Clean Architecture
- **Frontend**: Usar Angular Style Guide oficial
- **Commits**: Mensajes descriptivos en inglés

## 🐳 Desarrollo con Docker

### Servicios Disponibles

| Servicio | Puerto | Descripción | Perfil |
|----------|--------|-------------|--------|
| **db** | 5432 | PostgreSQL 16 | default |
| **pgadmin** | 5050 | Interfaz web para PostgreSQL | `admin` |
| **redis** | 6379 | Cache y sesiones | `cache` |
| **redis-insight** | 8001 | GUI para Redis | `admin` |
| **minio** | 9000/9001 | Almacenamiento S3-compatible | `storage` |
| **mailhog** | 8025/1025 | Servidor SMTP de pruebas | `mail` |
| **backend** | 8080/5005 | Spring Boot API + Debug | `development` |

### Comandos Básicos

```bash
# 🚀 Iniciar servicios esenciales
docker compose up -d db                    # Solo base de datos
docker compose up -d                       # Servicios por defecto

# 🔧 Desarrollo completo
docker compose --profile admin up -d       # + pgAdmin, Redis Insight
docker compose --profile full up -d        # Todos los servicios

# 📊 Monitoreo
docker compose ps                          # Ver estado de servicios
docker compose logs -f db                  # Ver logs en tiempo real
docker compose logs --tail=100 backend     # Ver últimas 100 líneas

# 🧹 Limpieza
docker compose down                        # Detener servicios
docker compose down -v                     # + Eliminar volúmenes
docker compose restart db                  # Reiniciar servicio específico
```

### Desarrollo Backend con Docker

```bash
# Construir imagen de desarrollo
docker build -t ecommerce-backend:dev --target development ./apps/ecom-backend

# Ejecutar con hot reload y debugging
docker compose up -d db backend

# Conectar debugger remoto al puerto 5005
# En IntelliJ/VS Code: Remote JVM Debug -> localhost:5005
```

### Perfiles de Docker Compose

```bash
# Desarrollo básico (db únicamente)
docker compose up -d

# Con herramientas de administración
docker compose --profile admin up -d

# Con cache (Redis)
docker compose --profile cache up -d

# Con almacenamiento de archivos (MinIO)
docker compose --profile storage up -d

# Con servidor de email de pruebas
docker compose --profile mail up -d

# Todo incluido
docker compose --profile full up -d
```

### Variables de Entorno

Copia `.env.example` a `.env` y personaliza los valores:

```bash
cp .env.example .env
```

**Variables principales:**
```bash
# Base de datos
POSTGRES_USER=codecake
POSTGRES_PASSWORD=codecake
POSTGRES_DB=codecake

# Puertos (opcional, usa defaults si no se especifica)
DB_PORT=5432
PGADMIN_PORT=5050
REDIS_PORT=6379
MINIO_API_PORT=9000
```

### URLs de Desarrollo

| Servicio | URL | Credenciales |
|----------|-----|--------------|
| **pgAdmin** | http://localhost:5050 | admin@ecommerce.local / admin |
| **Redis Insight** | http://localhost:8001 | - |
| **MinIO Console** | http://localhost:9001 | minioadmin / minioadmin |
| **MailHog Web** | http://localhost:8025 | - |
| **Backend API** | http://localhost:8080 | - |
| **Backend Debug** | localhost:5005 | (Remote debugging) |

### Solución de Problemas

```bash
# Verificar servicios activos
docker compose ps

# Ver logs de errores
docker compose logs db
docker compose logs backend

# Reiniciar servicios con problemas
docker compose restart db

# Limpiar y reiniciar completamente
docker compose down -v
docker system prune
docker compose up -d

# Acceder a contenedor para debugging
docker compose exec db psql -U codecake -d codecake
docker compose exec backend bash
```

### Datos de Prueba

Después de iniciar los servicios, puedes:

1. **Conectar a PostgreSQL** via pgAdmin (localhost:5050)
2. **Ver emails de prueba** en MailHog (localhost:8025)  
3. **Gestionar archivos** en MinIO (localhost:9001)
4. **Monitorear cache** en Redis Insight (localhost:8001)
