FROM python:3.11-slim

WORKDIR /app
COPY . .
EXPOSE 8082
CMD ["python3", "-m", "http.server", "8082", "--bind", "0.0.0.0"]


