# Use a lightweight base image
FROM alpine:latest

# Set the destination directory
WORKDIR /app

# Option A: Add a local file (works like COPY)
ADD hello.txt .

# Option B: Add and auto-extract a local tarball
ADD html5-boilerplate-9.0.0.tar.gz /app/extracted/

# Option C: Download a file from a URL
ADD https://the-trivia-api.com/v2/questions /app/data.json