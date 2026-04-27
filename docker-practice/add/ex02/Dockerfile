# Use a tiny, lightweight base image (Alpine Linux)
FROM alpine:latest

# Set the working directory so all subsequent commands run here
WORKDIR /app

# Task 1: Copy a single local file into the image
# Use COPY for standard file transfers as it's more transparent than ADD
COPY app.js .

# Task 2: Extract a compressed archive automatically
# ADD is used here specifically because it automatically unpacks .tar.gz files
ADD html5-boilerplate-9.0.0.tar.gz .

# Task 3: Copy a sensitive file
# COPY is preferred for security and predictability when no extraction is needed
COPY secret.txt .

# Task 4: Copy everything from the current local directory to the container
# This is the standard way to bundle your entire source code
COPY . .

# Task 5: Download a remote file
# We use RUN with curl instead of ADD because it allows us to clean up 
# cache/logs in the same layer, keeping the image size small
RUN apk add --no-cache curl && \
    curl -fsSL https://raw.githubusercontent.com/alpinelinux/aports/refs/heads/master/README.md -o readme.md

# Verification: Print file structure and content to the build logs for debugging
RUN echo "\n=== Directory Contents ===" && ls -la && \
    echo "\n=== Extracted Content ===" && ls -la sample-app/ && \
	 ls -d html5-boilerplate-*/ && \
    echo "\n=== Downloaded File ===" && head -n 3 readme.md


# Set the default command to open a shell when the container starts
CMD ["sh"]
