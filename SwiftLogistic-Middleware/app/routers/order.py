from fastapi import APIRouter, BackgroundTasks, HTTPException
from ...models import OrderCreate, OrderStatusUpdate
from ...services.order_orchestrator import process_order
import uuid

router = APIRouter()

@router.post("/orders", response_model=dict)
async def create_order(order: OrderCreate, background_tasks: BackgroundTasks):
    order_id = str(uuid.uuid4())
    
    # Start async processing
    background_tasks.add_task(process_order, order_id, order)
    
    return {"order_id": order_id, "message": "Order accepted - processing started"}