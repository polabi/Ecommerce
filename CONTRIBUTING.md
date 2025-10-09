# Guía de Contribución - Ecommerce Project

## 📋 Tabla de Contenidos
- [Configuración del Entorno](#configuración-del-entorno)
- [Estructura del Código](#estructura-del-código)
- [Convenciones de Código](#convenciones-de-código)
- [Flujo de Desarrollo](#flujo-de-desarrollo)
- [Testing](#testing)

## ⚙️ Configuración del Entorno

### Prerrequisitos
- **JDK 21** (para backend)
- **Node.js 20+** y **npm 10+** (para frontend)
- **Docker** y **Docker Compose** (para base de datos)
- **Git** configurado

### Setup Inicial
```bash
# 1. Clonar repositorio
git clone <repository-url>
cd ecommerce

# 2. Instalar dependencias frontend
npm ci

# 3. Iniciar base de datos
docker compose up -d db

# 4. Ejecutar backend (terminal separado)
cd apps/ecom-backend
./mvnw spring-boot:run    # Linux/Mac
.\mvnw.cmd spring-boot:run # Windows

# 5. Ejecutar frontend (terminal separado)
npx nx serve ecom-fronted
```

## 🏗️ Estructura del Código

### Backend (Spring Boot)
```
src/main/java/fr/codecake/ecom/
├── shared/                 # Código compartido entre dominios
│   ├── authentication/     # Lógica de autenticación
│   ├── error/             # Manejo centralizado de errores
│   └── jpa/               # Configuración JPA común
├── order/                 # Dominio de órdenes
│   └── domain/            # Entidades y lógica de negocio
└── wire/                  # Configuraciones de infraestructura
    ├── postgresql/        # Configuración base de datos
    └── security/          # Configuración Spring Security
```

### Frontend (Angular + Nx)
```
src/app/
├── shared/                # Componentes y servicios compartidos
│   └── layout/           # Componentes de layout (navbar, footer)
├── app.config.ts         # Configuración principal de la app
└── app.routes.ts         # Definición de rutas
```

## 📝 Convenciones de Código

### Java (Backend)
- **Clases**: PascalCase (`UserService`, `OrderRepository`)
- **Métodos y variables**: camelCase (`findById`, `userName`)
- **Constantes**: SNAKE_CASE (`MAX_RETRY_ATTEMPTS`)
- **Paquetes**: lowercase con puntos (`fr.codecake.ecom.order.domain`)

### TypeScript (Frontend)
- **Clases y interfaces**: PascalCase (`UserService`, `ProductModel`)
- **Métodos y variables**: camelCase (`getUserById`, `productList`)
- **Archivos**: kebab-case (`user-service.ts`, `product-list.component.ts`)
- **Componentes Angular**: PascalCase en clase, kebab-case en selector

### Comentarios y Documentación
- **Java**: Usar JavaDoc para clases y métodos públicos
- **TypeScript**: Usar JSDoc para componentes y servicios
- **Comentarios en línea**: Explicar el "por qué", no el "qué"

## 🔄 Flujo de Desarrollo

### 1. Branches
- `main`: Rama principal estable
- `feature/nombre-funcionalidad`: Nuevas características
- `bugfix/descripcion-bug`: Corrección de errores
- `docs/mejora-documentacion`: Actualizaciones de documentación

### 2. Commits
Usar [Conventional Commits](https://www.conventionalcommits.org/):

```bash
# Tipos de commit
feat: nueva funcionalidad
fix: corrección de bug
docs: cambios en documentación
style: formateo, sin cambios de código
refactor: refactoring de código
test: agregar o modificar tests
chore: tareas de mantenimiento

# Ejemplos
git commit -m "feat: add user registration endpoint"
git commit -m "docs: update README with setup instructions"
git commit -m "fix: resolve navigation issue in navbar component"
```

### 3. Pull Requests
- Título descriptivo
- Descripción clara del cambio
- Referencia a issues relacionados
- Screenshots si hay cambios UI

## 🧪 Testing

### Backend (Spring Boot)
```bash
# Ejecutar todos los tests
cd apps/ecom-backend
./mvnw test

# Tests específicos
./mvnw test -Dtest=UserServiceTest
```

### Frontend (Angular + Nx)
```bash
# Ejecutar tests unitarios
npx nx test ecom-fronted

# Tests en modo watch
npx nx test ecom-fronted --watch

# Tests con coverage
npx nx test ecom-fronted --coverage
```

### Linting
```bash
# Verificar código frontend
npx nx lint ecom-fronted

# Auto-fix issues menores
npx nx lint ecom-fronted --fix
```

## 🚀 Scripts Útiles

```bash
# Desarrollo
npm run serve              # Iniciar frontend
npm run build             # Construir para producción
npm run test              # Ejecutar todos los tests
npm run lint              # Verificar código

# Base de datos
docker compose up -d db    # Iniciar PostgreSQL
docker compose down        # Detener servicios
docker compose logs db     # Ver logs de base de datos

# Backend
./mvnw clean install      # Limpiar y compilar
./mvnw spring-boot:run    # Ejecutar en modo desarrollo
./mvnw test               # Ejecutar tests
```

## 🐛 Debugging

### Backend
- Usar puerto 8080 para la aplicación
- Logs disponibles en consola durante desarrollo
- Configuración de debug en `application-local.yml`

### Frontend
- Usar Angular DevTools en Chrome
- Console.log para debugging básico
- Nx console para comandos gráficos

## 📚 Recursos Adicionales

- [Spring Boot Documentation](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Angular Documentation](https://angular.io/docs)
- [Nx Documentation](https://nx.dev/getting-started/intro)
- [Tailwind CSS](https://tailwindcss.com/docs)
- [DaisyUI Components](https://daisyui.com/components/)

---

¡Gracias por contribuir al proyecto! 🎉