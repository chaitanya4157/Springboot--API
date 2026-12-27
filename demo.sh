#!/usr/bin/env bash
# Run while the application is running: bash demo.sh
URL=http://localhost:8080/employees

echo "1. List employees"
curl -s "$URL"; echo

echo "2. Add an employee"
curl -i -s -X POST "$URL" -H "Content-Type: application/json" \
  -d '{"employee_id":"4","first_name":"Dana","last_name":"Kim","email":"dana.kim@example.com","title":"Designer"}'; echo

echo "3. List employees again"
curl -s "$URL"; echo
