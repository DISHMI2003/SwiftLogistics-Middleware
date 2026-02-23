from fastapi import FastAPI, WebSocket, WebSocketDisconnect
from fastapi.staticfiles import StaticFiles
import asyncio
from .routers import order
from .messaging.rabbitmq import start_rabbitmq_consumer
from .websocket.connection import active_connections

app = FastAPI(title="SwiftLogistics Middleware Prototype")

app.include_router(order.router, prefix="/api")

# Mount simple static client
app.mount("/static", StaticFiles(directory="../static"), name="static")

@app.on_event("startup")
async def startup_event():
    asyncio.create_task(start_rabbitmq_consumer())

# Simple in-memory status store (for demo)
order_statuses = {}  # order_id -> {"status": "...", "details": "..."}

@app.get("/status/{order_id}")
async def get_status(order_id: str):
    return order_statuses.get(order_id, {"status": "NOT_FOUND", "details": "Order not processed yet"})

# WebSocket endpoint for real-time updates
@app.websocket("/ws/status/{order_id}")
async def websocket_endpoint(websocket: WebSocket, order_id: str):
    await websocket.accept()
    active_connections[order_id] = websocket
    try:
        while True:
            await websocket.receive_text()  # keep connection alive
    except WebSocketDisconnect:
        del active_connections[order_id]