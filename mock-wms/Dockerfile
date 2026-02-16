FROM python:3.11-slim

WORKDIR /app
COPY . .
EXPOSE 8083
CMD ["python3", "-m", "http.server", "8083", "--bind", "0.0.0.0"]

