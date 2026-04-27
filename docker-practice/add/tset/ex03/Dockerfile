# 1. Base Image: Nginx on Alpine is chosen for its tiny footprint (approx. 5MB).
FROM nginx:alpine

# 2. WORKDIR: Sets the context for all following instructions. 
# For Nginx, this is the default folder it watches to serve web content.
WORKDIR /usr/share/nginx/html

# 3. Cleanup: Removes the default "Welcome to Nginx" page to ensure 
# our own files don't conflict or get buried.
RUN rm -rf ./*

# 4. ADD vs. Remote URLs: 
# IMPORTANT: When ADD pulls from a URL, it DOES NOT auto-extract.
# We use a direct CDN link because it provides a raw binary stream with 
# valid 'Magic Bytes' (1F 8B), which prevents the 'invalid magic' error.
ADD https://dl-cdn.alpinelinux.org/alpine/v3.19/main/x86_64/APKINDEX.tar.gz /tmp/repo.tar.gz

# 5. Extraction Layer:
# Since the file was a remote URL, we must manually run 'tar'.
# -x: extract | -z: unzip (gzip) | -f: file
# -C /tmp/: redirects the output so we don't clutter the public web folder.
RUN tar -xzf /tmp/repo.tar.gz -C /tmp/ && \
    echo "Extracted contents:" && \
    ls -la /tmp/ | head -10

# 6. Verification Page: Creates a simple index.html so you can 
# verify the container is running by visiting http://localhost:8080.
RUN echo "<h1>Docker ADD Practice Working!</h1>" > index.html

# 7. Execution: Starts Nginx in the foreground so the container stays alive.
CMD ["nginx", "-g", "daemon off;"]
