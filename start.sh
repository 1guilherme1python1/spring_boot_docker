#!/bin/bash

set -e

IMAGE_NAME="base-app"
CONTAINER_NAME="base-app-container"
PORT=8081

echo "🔨 Buildando a imagem Docker..."
docker build -t $IMAGE_NAME .

echo "🧹 Removendo container antigo (se existir)..."
docker rm -f $CONTAINER_NAME 2>/dev/null || true

echo "🚀 Subindo container..."
docker run -d \
  --name $CONTAINER_NAME \
  -p $PORT:8081 \
  $IMAGE_NAME

echo "✅ Aplicação rodando em http://localhost:$PORT"
