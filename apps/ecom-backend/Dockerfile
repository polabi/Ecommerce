# ===========================================================================
# ECOMMERCE BACKEND - DOCKERFILE (MULTI-STAGE BUILD)
# ===========================================================================
# This Dockerfile creates optimized images for both development and production
# 
# Build commands:
#   docker build -t ecommerce-backend .                    # Production build
#   docker build --target development -t ecommerce-dev .   # Development build
#
# Run commands:
#   docker run -p 8080:8080 ecommerce-backend             # Production
#   docker run -p 8080:8080 -v $(pwd):/workspace ecommerce-dev # Development

# ===========================================================================
# STAGE 1: Build Dependencies and Cache
# ===========================================================================
FROM maven:3.9-eclipse-temurin-21-alpine AS dependencies

WORKDIR /workspace

# Copy only pom.xml first to leverage Docker layer caching
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw mvnw.cmd ./

# Download dependencies (this layer will be cached unless pom.xml changes)
RUN chmod +x mvnw && \
    ./mvnw dependency:resolve dependency:resolve-sources -B

# ===========================================================================
# STAGE 2: Development Environment
# ===========================================================================
FROM dependencies AS development

WORKDIR /workspace

# Install development tools
RUN apk add --no-cache \
    curl \
    jq \
    git \
    bash \
    vim

# Copy source code
COPY src ./src

# Expose ports
EXPOSE 8080 5005

# Development command with debugging enabled
CMD ["./mvnw", "spring-boot:run", \
     "-Dspring-boot.run.profiles=local", \
     "-Dspring-boot.run.jvmArguments=-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:5005"]

# ===========================================================================
# STAGE 3: Build Application
# ===========================================================================
FROM dependencies AS builder

WORKDIR /workspace

# Copy source code
COPY src ./src

# Build the application
RUN ./mvnw clean package -DskipTests -B

# ===========================================================================
# STAGE 4: Production Runtime
# ===========================================================================
FROM eclipse-temurin:21-jre-alpine AS production

# Create non-root user for security
RUN addgroup -g 1001 -S ecommerce && \
    adduser -u 1001 -S ecommerce -G ecommerce

WORKDIR /app

# Install runtime dependencies
RUN apk add --no-cache \
    curl \
    tzdata && \
    rm -rf /var/cache/apk/*

# Copy built JAR from builder stage
COPY --from=builder /workspace/target/*.jar app.jar

# Change ownership to non-root user
RUN chown -R ecommerce:ecommerce /app
USER ecommerce

# Health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=60s --retries=3 \
    CMD curl -f http://localhost:8080/actuator/health || exit 1

# Expose port
EXPOSE 8080

# JVM optimization for containers
ENV JAVA_OPTS="-XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0 -XX:+ExitOnOutOfMemoryError"

# Run the application
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]

# ===========================================================================
# LABELS
# ===========================================================================
LABEL maintainer="Ecommerce Team" \
      description="Spring Boot Ecommerce Backend Application" \
      version="0.0.1" \
      org.opencontainers.image.source="https://github.com/polabi/ecommerce" \
      org.opencontainers.image.description="Ecommerce backend API built with Spring Boot" \
      org.opencontainers.image.licenses="MIT"