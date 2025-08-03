#!/bin/bash

# HR System Setup Script
# This script sets up and runs the complete HR & Payroll Management System

set -e

echo "🚀 Starting HR System Setup..."

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Function to print colored output
print_status() {
    echo -e "${BLUE}[INFO]${NC} $1"
}

print_success() {
    echo -e "${GREEN}[SUCCESS]${NC} $1"
}

print_warning() {
    echo -e "${YELLOW}[WARNING]${NC} $1"
}

print_error() {
    echo -e "${RED}[ERROR]${NC} $1"
}

# Check if Docker is installed
check_docker() {
    print_status "Checking Docker installation..."
    if ! command -v docker &> /dev/null; then
        print_error "Docker is not installed. Please install Docker first."
        exit 1
    fi
    
    if ! command -v docker-compose &> /dev/null; then
        print_error "Docker Compose is not installed. Please install Docker Compose first."
        exit 1
    fi
    
    print_success "Docker and Docker Compose are installed"
}

# Check if required ports are available
check_ports() {
    print_status "Checking if required ports are available..."
    
    local ports=(3000 3001 8080 5432)
    local unavailable_ports=()
    
    for port in "${ports[@]}"; do
        if lsof -Pi :$port -sTCP:LISTEN -t >/dev/null 2>&1; then
            unavailable_ports+=($port)
        fi
    done
    
    if [ ${#unavailable_ports[@]} -ne 0 ]; then
        print_warning "The following ports are already in use: ${unavailable_ports[*]}"
        print_warning "Please stop the services using these ports or modify the configuration"
        read -p "Do you want to continue anyway? (y/N): " -n 1 -r
        echo
        if [[ ! $REPLY =~ ^[Yy]$ ]]; then
            exit 1
        fi
    fi
    
    print_success "All required ports are available"
}

# Create environment file
setup_environment() {
    print_status "Setting up environment variables..."
    
    if [ ! -f .env ]; then
        cp env.example .env
        print_success "Created .env file from template"
    else
        print_warning ".env file already exists, skipping..."
    fi
}

# Build and start services
start_services() {
    print_status "Building and starting services..."
    
    # Stop any existing containers
    docker-compose down --remove-orphans
    
    # Build images
    print_status "Building Docker images..."
    docker-compose build --no-cache
    
    # Start services
    print_status "Starting services..."
    docker-compose up -d
    
    print_success "Services started successfully"
}

# Wait for services to be ready
wait_for_services() {
    print_status "Waiting for services to be ready..."
    
    # Wait for PostgreSQL
    print_status "Waiting for PostgreSQL..."
    until docker-compose exec -T postgres pg_isready -U hr_user -d hr_system; do
        sleep 2
    done
    print_success "PostgreSQL is ready"
    
    # Wait for Spring Boot backend
    print_status "Waiting for Spring Boot backend..."
    until curl -f http://localhost:8080/actuator/health >/dev/null 2>&1; do
        sleep 5
    done
    print_success "Spring Boot backend is ready"
    
    # Wait for Node.js microservice
    print_status "Waiting for Node.js microservice..."
    until curl -f http://localhost:3001/health >/dev/null 2>&1; do
        sleep 5
    done
    print_success "Node.js microservice is ready"
    
    # Wait for React frontend
    print_status "Waiting for React frontend..."
    until curl -f http://localhost:3000 >/dev/null 2>&1; do
        sleep 5
    done
    print_success "React frontend is ready"
}

# Display system information
show_system_info() {
    print_success "🎉 HR System is now running!"
    echo
    echo "📋 System Information:"
    echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
    echo "🌐 Frontend (React):     http://localhost:3000"
    echo "🔧 Backend (Spring):     http://localhost:8080"
    echo "📧 Microservice (Node):  http://localhost:3001"
    echo "🗄️  Database (PostgreSQL): localhost:5432"
    echo "📚 API Documentation:    http://localhost:8080/swagger-ui.html"
    echo
    echo "👥 Default Users:"
    echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
    echo "🔑 Admin:     admin@hr.com / admin123"
    echo "👤 HR:        hr@hr.com / hr123"
    echo "👷 Employee:  employee@hr.com / employee123"
    echo
    echo "📁 Project Structure:"
    echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
    echo "📂 frontend/     - React application"
    echo "📂 backend/      - Spring Boot API"
    echo "📂 microservice/ - Node.js microservice"
    echo "📂 database/     - Database scripts"
    echo "📂 postman/      - API collection"
    echo
    echo "🛠️  Useful Commands:"
    echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
    echo "📊 View logs:           docker-compose logs -f"
    echo "🛑 Stop services:       docker-compose down"
    echo "🔄 Restart services:    docker-compose restart"
    echo "🧹 Clean up:           docker-compose down -v --remove-orphans"
    echo
    echo "📖 Next Steps:"
    echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
    echo "1. Open http://localhost:3000 in your browser"
    echo "2. Login with one of the default users"
    echo "3. Explore the different modules"
    echo "4. Import the Postman collection for API testing"
    echo "5. Check the README.md for detailed documentation"
}

# Main execution
main() {
    echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
    echo "🏢 HR & Payroll Management System Setup"
    echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
    echo
    
    check_docker
    check_ports
    setup_environment
    start_services
    wait_for_services
    show_system_info
}

# Run main function
main "$@" 