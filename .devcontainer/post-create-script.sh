#!/usr/bin/env bash

# Enable git auto-complete
echo "source /usr/share/bash-completion/completions/git" >> ~/.bashrc

# Install playwright
cd test
npm i && npx playwright install && npx playwright install-deps