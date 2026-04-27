# Use the official Nginx base image
FROM nginx:alpine

# Set the directory where Nginx serves static files
WORKDIR /usr/share/nginx/html

# Clear any default Nginx files
RUN rm -rf ./*

# REALISTIC PRACTICE: Use ADD to download and auto-extract a remote website template
# Example: Adding a sample portfolio site as a tarball from a URL
ADD https://github.com ./

# NOTE: Since ADD extracts local archives but ONLY downloads remote ones without 
# extracting, you might need a RUN command to finish the job for remote URLs.
# For local archives, use:
# ADD my-site-assets.tar.gz ./ 