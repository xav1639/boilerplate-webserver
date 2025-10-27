#!/bin/bash

readonly RED='\033[31m'
readonly GREEN='\033[32m'
readonly NC='\033[0m'

working_directory=$(dirname "$0")

reset_db() {
  cd "${working_directory}/docker" || exit
  docker compose up -d --force-recreate db-primary
}

if reset_db; then
  echo -e "\n${GREEN}Successfully reset database.${NC}"
else
  echo -e "\n${RED}Something went wrong resetting database.${NC}"
fi
