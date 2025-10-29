#!/bin/bash

commit_msg_file="$1"

npx commitlint --edit "$commit_msg_file"

