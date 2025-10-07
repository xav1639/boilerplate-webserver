#!/bin/bash

readonly RED='\033[31m'
readonly GREEN='\033[32m'
readonly NC='\033[0m'

echo "Building development environment"

echo "Checking if docker is installed"

echo "Pulling latest docker PostgreSQL images"
docker pull postgres:18-alpine
echo "Latest PostgreSQL image pulled"

echo "Starting PostgreSQL instance"
run_postgres_docker() {
  docker run --name boilerplate-postgres -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=password -e POSTGRES_DB=boilerplate-postgres -d -p 5432:5432 postgres:18-alpine
}

if run_postgres_docker; then
  echo -e "\n${GREEN}Successfully started PostgreSQL database${NC}"
else
  echo -e "\n${RED}Something went wrong starting PostgreSQL database${NC}"
fi
