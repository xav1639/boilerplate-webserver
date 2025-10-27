#!/bin/bash

readonly RED='\033[31m'
readonly GREEN='\033[32m'
readonly NC='\033[0m'

echo "Building development environment"

working_directory=$(dirname "$0")

run_docker_compose() {
  cd "${working_directory}/docker" || exit
  docker compose up --detach
  cd .. || exit
}

if run_docker_compose; then
  echo -e "\n${GREEN}Successfully started local development environment${NC}"
else
  echo -e "\n${RED}Something went wrong starting local development environment${NC}"
fi
