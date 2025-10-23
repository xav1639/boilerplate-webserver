#!/bin/bash
set -e

readonly RED='\033[31m'
readonly GREEN='\033[32m'
readonly NC='\033[0m'

helpFunction() {
  echo "Usage: $0 <curl options>"
  printf "\n\tAside from authentication headers, append all curl options as arguments to this script\n"
  printf "\n\ti.e. \`./authenticated_curl.sh -X GET 'http://localhost:8080/my/path'\`\n"
  echo ""
  exit 1
}

while getopts "h" opt
do
  case "$opt" in
    h ) helpFunction ;;
    ? )
  esac
done

code_verifier=$(openssl rand -base64 32 | tr -d '=' | tr '+/' '-_')
code_challenge=$(echo -n "$code_verifier" | openssl dgst -sha256 -binary | openssl base64 | tr -d '=' | tr '+/' '-_')

username="badmin"
password="password"

base_url="http://localhost:7080"
realm="boilerplate-local"
client="boilerplate-local-client"
redirect_uri="http://localhost:3000/"

code_response=$(curl -si "${base_url}/realms/${realm}/protocol/openid-connect/auth?client_id=${client}&redirect_uri=${redirect_uri}&response_type=code&scope=openid&code_challenge=${code_challenge}&code_challenge_method=S256")
code_response_cookies=$(echo "$code_response" | grep -i "^set-cookie:" | sed 's/set-cookie: //I' | awk '{print $1}' | tr -d '\r' | paste -sd ';' -)

login_url=$(echo "$code_response" | grep -oP 'action="[^"]+' | cut -d'"' -f2 | sed 's/&amp;/\&/g')
login_response=$(curl -si \
  -H "Cookie: $code_response_cookies" \
  -d "username=${username}" \
  -d "password=${password}" \
  "${login_url}")

authorization_code=$(echo "$login_response" | grep -i "^location:" | grep -oP 'code=\K[^&\r\n ]+')

if [ -z "$authorization_code" ]; then
  echo "${RED}FAILED TO GET CODE. Full response:${NC}"
  echo "$login_response"
  exit 1
fi

access_token_response=$(curl -s -X POST "${base_url}/realms/${realm}/protocol/openid-connect/token" \
  -d "client_id=${client}" \
  -d "grant_type=authorization_code" \
  -d "code=${authorization_code}" \
  -d "redirect_uri=${redirect_uri}" \
  -d "code_verifier=${code_verifier}" | jq '.')

access_token=$(echo "$access_token_response" | jq -r '.access_token')

api_response=$(curl -H "Authorization: Bearer $access_token" "$@")

echo "$api_response"
