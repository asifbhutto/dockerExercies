
#Key Rules for ADD
- Auto-Extraction: Local .tar, .gz, and .bz2 files are automatically unpacked into the destination.
- URL Downloads: Files from URLs are downloaded but not extracted.
- Best Practice: Use COPY for simple local file transfers. Use ADD only when you specifically need the URL download or auto-extraction features.

```bash
 > docker run -it --rm add-demo sh
 
/app # ls -al . ./extracted/
.:
total 20
drwxr-xr-x    1 root     root          4096 Apr 27 14:03 .
drwxr-xr-x    1 root     root          4096 Apr 27 14:06 ..
-rw-------    1 root     root          3533 Jan  1  1970 data.json
drwxr-xr-x    3 root     root          4096 Apr 27 14:03 extracted
-rwxr-xr-x    1 root     root            13 Apr 27 10:04 hello.txt

./extracted/:
total 12
drwxr-xr-x    3 root     root          4096 Apr 27 14:03 .
drwxr-xr-x    1 root     root          4096 Apr 27 14:03 ..
drwxrwxr-x    7 root     root          4096 Dec  6  2023 html5-boilerplate-9.0.0

Or 

> docker run --rm add-demo ls -al /app /app/extracted

/app:
total 20
drwxr-xr-x    1 root     root          4096 Apr 27 14:03 .
drwxr-xr-x    1 root     root          4096 Apr 27 14:04 ..
-rw-------    1 root     root          3533 Jan  1  1970 data.json
drwxr-xr-x    3 root     root          4096 Apr 27 14:03 extracted
-rwxr-xr-x    1 root     root            13 Apr 27 10:04 hello.txt

/app/extracted:
total 12
drwxr-xr-x    3 root     root          4096 Apr 27 14:03 .
drwxr-xr-x    1 root     root          4096 Apr 27 14:03 ..
drwxrwxr-x    7 root     root          4096 Dec  6  2023 html5-boilerplate-9.0.0


```

Here's a **Markdown editor** view of your comparison table, formatted cleanly:

```markdown
# 📦 COPY vs ADD — Dockerfile Instruction Comparison

| Feature            | COPY           | ADD            |
|--------------------|----------------|----------------|
| Local Files        | ✅ Supported   | ✅ Supported   |
| Remote URLs        | ❌ No          | ✅ Supported   |
| Auto-Extraction    | ❌ No          | ✅ Supported (Local only) |

> 💡 **Tip:** Prefer `COPY` unless you specifically need URL fetching or automatic archive extraction.

```

