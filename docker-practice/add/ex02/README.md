# Step 1: Setup Practice Environment

``` tree
ex02/
├── app.js
├── config.ini
├── html5-boilerplate-9.0.0.tar.gz
├── secret.txt
└── sample-app/       <-- (Local folder)
    └── index.html
```
  
---
    
# Create test files
echo "console.log('Hello from app.js');" > app.js
echo "version=1.0.0" > config.ini

# Create a sample tar.gz archive
Windows
Invoke-WebRequest -Uri https://codeload.github.com/h5bp/html5-boilerplate/tar.gz/v9.0.0 -OutFile html5-boilerplate-9.0.0.tar.gz

Linux
wget https://github.com -O wget https://github.com -O html5-boilerplate-9.0.0.tar.gz

# Create a simple text file to copy
echo "This is a secret file" > secret.txt

