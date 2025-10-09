# ===========================================================================
# ECOMMERCE DEVELOPMENT MAKEFILE
# ===========================================================================
# Simplifies common development tasks with easy-to-remember commands
#
# Usage:
#   make help          # Show available commands
#   make start         # Start development environment
#   make logs          # View application logs
#   make clean         # Clean everything and restart

.DEFAULT_GOAL := help
.PHONY: help install start stop restart logs clean build test lint format

# ===========================================================================
# COLORS FOR OUTPUT
# ===========================================================================
RED=\033[0;31m
GREEN=\033[0;32m
YELLOW=\033[0;33m
BLUE=\033[0;34m
NC=\033[0m # No Color

# ===========================================================================
# HELP COMMAND
# ===========================================================================
help: ## 📋 Show available commands
	@echo "$(BLUE)🚀 Ecommerce Development Commands$(NC)"
	@echo ""
	@grep -E '^[a-zA-Z_-]+:.*?## .*$$' $(MAKEFILE_LIST) | sort | awk 'BEGIN {FS = ":.*?## "}; {printf "  $(GREEN)%-15s$(NC) %s\n", $$1, $$2}'
	@echo ""
	@echo "$(YELLOW)📖 For more details, see README.md$(NC)"

# ===========================================================================
# INSTALLATION & SETUP
# ===========================================================================
install: ## 📦 Install all dependencies (npm + docker images)
	@echo "$(BLUE)📦 Installing dependencies...$(NC)"
	npm ci
	docker compose pull
	@echo "$(GREEN)✅ Installation completed!$(NC)"

setup: ## 🔧 Complete development setup
	@echo "$(BLUE)🔧 Setting up development environment...$(NC)"
	cp .env.example .env || echo ".env already exists"
	npm ci
	docker compose --profile admin up -d
	@echo "$(GREEN)🎉 Setup completed! Check URLs in README.md$(NC)"

# ===========================================================================
# DEVELOPMENT COMMANDS
# ===========================================================================
start: ## 🚀 Start development environment (database + backend + frontend)
	@echo "$(BLUE)🚀 Starting development environment...$(NC)"
	docker compose up -d db
	@echo "$(YELLOW)⏳ Waiting for database to be ready...$(NC)"
	sleep 5
	@echo "$(GREEN)✅ Development environment started!$(NC)"
	@echo "$(BLUE)Next steps:$(NC)"
	@echo "  - Backend: cd apps/ecom-backend && ./mvnw spring-boot:run"
	@echo "  - Frontend: npm run start"

start-full: ## 🌟 Start complete environment (all services)
	@echo "$(BLUE)🌟 Starting complete development environment...$(NC)"
	docker compose --profile full up -d
	@echo "$(GREEN)✅ Complete environment started!$(NC)"

start-backend-docker: ## 🏃 Start backend in Docker with hot reload
	@echo "$(BLUE)🏃 Starting backend in Docker...$(NC)"
	docker compose up -d db backend
	@echo "$(GREEN)✅ Backend started with debugging on port 5005$(NC)"

# ===========================================================================
# SERVICE MANAGEMENT
# ===========================================================================
stop: ## ⏹️  Stop all services
	@echo "$(YELLOW)⏹️  Stopping all services...$(NC)"
	docker compose down
	@echo "$(GREEN)✅ All services stopped$(NC)"

restart: ## 🔄 Restart all services
	@echo "$(YELLOW)🔄 Restarting services...$(NC)"
	docker compose restart
	@echo "$(GREEN)✅ Services restarted$(NC)"

# ===========================================================================
# MONITORING & DEBUGGING
# ===========================================================================
logs: ## 📄 View logs from all services
	docker compose logs -f

logs-db: ## 🐘 View database logs
	docker compose logs -f db

logs-backend: ## ⚙️  View backend logs
	docker compose logs -f backend

ps: ## 📊 Show running containers
	docker compose ps

# ===========================================================================
# DATABASE OPERATIONS
# ===========================================================================
db-shell: ## 🐘 Connect to PostgreSQL shell
	docker compose exec db psql -U codecake -d codecake

db-reset: ## 🗑️  Reset database (⚠️  DESTRUCTIVE)
	@echo "$(RED)⚠️  This will delete all data!$(NC)"
	@read -p "Are you sure? (y/N): " confirm && [ "$$confirm" = "y" ]
	docker compose down -v
	docker compose up -d db
	@echo "$(GREEN)✅ Database reset completed$(NC)"

# ===========================================================================
# DEVELOPMENT TOOLS
# ===========================================================================
build: ## 🔨 Build frontend for production
	@echo "$(BLUE)🔨 Building frontend...$(NC)"
	npm run build:prod
	@echo "$(GREEN)✅ Frontend built successfully$(NC)"

test: ## 🧪 Run all tests
	@echo "$(BLUE)🧪 Running tests...$(NC)"
	npm run test
	npm run test:backend
	@echo "$(GREEN)✅ All tests completed$(NC)"

lint: ## 🔍 Run linting
	@echo "$(BLUE)🔍 Running linting...$(NC)"
	npm run lint
	@echo "$(GREEN)✅ Linting completed$(NC)"

lint-fix: ## 🔧 Fix linting issues automatically
	@echo "$(BLUE)🔧 Fixing linting issues...$(NC)"
	npm run lint:fix
	@echo "$(GREEN)✅ Linting issues fixed$(NC)"

format: ## 💅 Format code with Prettier
	@echo "$(BLUE)💅 Formatting code...$(NC)"
	npm run format
	@echo "$(GREEN)✅ Code formatted$(NC)"

# ===========================================================================
# CLEANUP COMMANDS
# ===========================================================================
clean: ## 🧹 Clean everything and restart fresh
	@echo "$(YELLOW)🧹 Cleaning development environment...$(NC)"
	docker compose down -v
	docker system prune -f
	rm -rf node_modules 2>/dev/null || true
	rm -rf apps/ecom-backend/target 2>/dev/null || true
	npm ci
	docker compose up -d db
	@echo "$(GREEN)✅ Environment cleaned and restarted$(NC)"

clean-docker: ## 🐳 Clean Docker resources
	@echo "$(YELLOW)🐳 Cleaning Docker resources...$(NC)"
	docker compose down -v
	docker system prune -f
	docker volume prune -f
	@echo "$(GREEN)✅ Docker resources cleaned$(NC)"

# ===========================================================================
# QUICK ACCESS TO TOOLS
# ===========================================================================
pgadmin: ## 🔗 Open pgAdmin in browser
	@echo "$(BLUE)🔗 Opening pgAdmin...$(NC)"
	@echo "URL: http://localhost:5050"
	@echo "Login: admin@ecommerce.local / admin"

redis-ui: ## 🔗 Open Redis Insight in browser
	@echo "$(BLUE)🔗 Opening Redis Insight...$(NC)"
	@echo "URL: http://localhost:8001"

minio: ## 🔗 Open MinIO console in browser
	@echo "$(BLUE)🔗 Opening MinIO Console...$(NC)"
	@echo "URL: http://localhost:9001"
	@echo "Login: minioadmin / minioadmin"

mailhog: ## 🔗 Open MailHog in browser
	@echo "$(BLUE)🔗 Opening MailHog...$(NC)"
	@echo "URL: http://localhost:8025"

# ===========================================================================
# DEVELOPMENT SHORTCUTS
# ===========================================================================
dev: start ## 🚀 Alias for 'start' command
	@echo "$(GREEN)💡 Use 'make start-full' for all services$(NC)"

quick: ## ⚡ Quick start (db only)
	docker compose up -d db
	@echo "$(GREEN)⚡ Quick start completed - database ready!$(NC)"