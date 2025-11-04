#!/bin/bash

input_files=("$@")

detekt_input=$(IFS=,;printf  "%s" "${input_files[*]}")

detekt --input "$detekt_input" 2>&1
