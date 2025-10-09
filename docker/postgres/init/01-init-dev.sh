#!/bin/bash
# ===========================================================================
# POSTGRESQL INITIALIZATION SCRIPT
# ===========================================================================
# This script runs when PostgreSQL container starts for the first time
# It creates additional databases and configurations for development

set -e

echo "🐘 Initializing PostgreSQL for Ecommerce development..."

# Create additional databases for testing
psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname "$POSTGRES_DB" <<-EOSQL
    -- Create test database
    CREATE DATABASE ecommerce_test;
    
    -- Create development user with specific permissions
    CREATE USER ecommerce_dev WITH PASSWORD 'dev_password';
    GRANT ALL PRIVILEGES ON DATABASE $POSTGRES_DB TO ecommerce_dev;
    GRANT ALL PRIVILEGES ON DATABASE ecommerce_test TO ecommerce_dev;
    
    -- Enable necessary extensions
    \c $POSTGRES_DB;
    CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
    CREATE EXTENSION IF NOT EXISTS "pgcrypto";
    
    \c ecommerce_test;
    CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
    CREATE EXTENSION IF NOT EXISTS "pgcrypto";
    
    -- Log success
    \echo '✅ Database initialization completed successfully!'
EOSQL

echo "🎉 PostgreSQL initialization finished!"