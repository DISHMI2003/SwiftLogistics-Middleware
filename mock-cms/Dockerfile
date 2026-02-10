FROM python:3.12-alpine

WORKDIR /app

# Optional: copy any mock files / static content
COPY . .

# Expose the port you'll use
EXPOSE 8082

CMD ["python3", "-m", "http.server", "8082"]

