#!/bin/bash

input_files=("$@")

ktlint "${input_files[@]}"
