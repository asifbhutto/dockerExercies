# 1. Base Image: Uses Nginx on Alpine Linux for a tiny, production-ready web server.
FROM nginx:alpine

# 2. WORKDIR: Sets the context. Nginx automatically serves content from this specific directory.
WORKDIR /usr/share/nginx/html

# 3. ADD Instruction:
# Downloads the remote .tar.gz file and saves it as /tmp/site.tar.gz.
# NOTE: Because it's a URL, Docker DOES NOT auto-extract it; it arrives compressed.
# We use codeload.github.com because it provides a direct binary stream (valid Magic Bytes).
ADD https://codeload.github.com/h5bp/html5-boilerplate/tar.gz/v9.0.0 /tmp/site.tar.gz

# 4. Extraction & Cleanup Layer:
# - tar: Unpacks the compressed file into /tmp/.
# - cp: Copies the 'dist' (distribution) folder contents into our WORKDIR (.).
# - rm: Deletes the source archive and temp folder in the SAME layer to keep the image small.
# - echo: Provides a visual confirmation if you build with --progress=plain.
RUN tar -xzf /tmp/site.tar.gz -C /tmp/ && \
    cp -r /tmp/html5-boilerplate-9.0.0/dist/* . && \
    rm -rf /tmp/* && \
    echo "Website extracted successfully!"

# 5. EXPOSE: Informs Docker that the container listens on port 80 at runtime.
EXPOSE 80
