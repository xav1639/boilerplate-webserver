#!/bin/bash

detekt-cli --build-upon-default-config --config detekt.yaml --excludes '**/build/**' 2>&1
