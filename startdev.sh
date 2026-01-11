docker build -f Dockerfile.dev -t base-app-dev .

docker run -it \
  -p 8081:8081 \
  -v $(pwd):/app \
  base-app-dev
