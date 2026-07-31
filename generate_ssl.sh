#!/usr/bin/env bash

set -e

SSL_DIR="./ssl"

mkdir -p "$SSL_DIR"

openssl req \
    -x509 \
    -nodes \
    -days 365 \
    -newkey rsa:2048 \
    -keyout "$SSL_DIR/selfsigned.key" \
    -out "$SSL_DIR/selfsigned.crt" \
    -subj "/C=ES/ST=Madrid/L=Madrid/O=Transcendence/OU=Development/CN=localhost"

echo "SSL certificates generated successfully:"
echo "  - $SSL_DIR/selfsigned.crt"
echo "  - $SSL_DIR/selfsigned.key"