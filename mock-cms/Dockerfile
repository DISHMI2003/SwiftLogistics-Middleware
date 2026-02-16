FROM python:3.11-slim

WORKDIR /app

# Copy all files in the mock-cms folder (e.g., index.html, any static files)
COPY . .

EXPOSE 8081

# Run Python's built-in HTTP server on port 8081
CMD ["python3", "-m", "http.server", "8081", "--bind", "0.0.0.0"]



