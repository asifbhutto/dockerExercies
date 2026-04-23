Here's the explanation of the image and the formatted text in pure Markdown:

---

## Understanding Docker Images & Environment Variables

### How Images and Containers Work Together

As shown in **Figure 3.4**:

- **The Docker Image** sets a **default** environment variable (e.g., `TARGET=google.com`)
- **The Container** can override that default by setting its **own** environment variable at runtime

This layered approach allows the same image to be used flexibly across different environments without rebuilding.


![Figure 3.4 - Environment Variables in Docker](./web-ping.png)

```
Container 1 sets an environment variable that overrides the default.
           ↓
    TARGET=google.com
           ↓
      web-ping
      container1
           ↓
        [image]
           ↓
The Docker image sets a default environment variable.
```

---

## JVM Tuning Flags Explained

### The Command

```dockerfile
# CMD to run the app with JVM tuning
CMD ["java", \
     "-XX:MaxRAMPercentage=75.0", \
     "-XX:InitialRAMPercentage=50.0", \
     "-XX:+UseParallelGC", \
     "-XshowSettings:vm", \
     "-jar", "app.jar"]
```

### What These Flags Do

| Flag | Purpose |
|------|---------|
| `-XX:MaxRAMPercentage=75.0` | Tells the JVM to use up to **75%** of the total memory assigned to the Docker container. This leaves 25% for the OS and overhead, preventing "Out Of Memory" (OOM) kills. |
| `-XX:InitialRAMPercentage=50.0` | Pre-allocates **50%** of the memory at startup to avoid "resizing" pauses during execution. |
| `-XX:+UseParallelGC` | For a simple "ping" app, the **Parallel Garbage Collector** is usually more efficient and uses less CPU/RAM than the default G1GC. |
| `-XshowSettings:vm` | Prints the actual memory limits the JVM is using to the logs on startup (great for debugging). |

---

## Try It Now

### Step 1: Run a container from the image

```bash
docker container run -d --name web-ping web-ping:latest
```

### Step 2: View the application logs

```bash
docker container logs web-ping
```

### Step 3: Remove the existing container and run a new one with a custom `TARGET` environment variable

```bash
docker rm -f web-ping
docker container run --env TARGET=google.com web-ping:latest
```

---

## Overriding Configuration

If you want to customize the **target** or the **ping frequency** at runtime, use the `-e` flag to override environment variables:

```bash
docker run -e TARGET="google.com" -e INTERVAL="5000" \
  --name web-ping-custom web-ping-image
```

### Key Takeaway

> **Environment variables in Docker allow you to change application behavior without modifying the image.** This follows the principle of separating configuration from code.