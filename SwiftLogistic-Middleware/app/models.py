from pydantic import BaseModel
from typing import List, Optional

class Address(BaseModel):
    street: str
    city: str
    postal_code: str

class OrderCreate(BaseModel):
    client_id: str
    items: List[str]
    addresses: List[Address]

class OrderStatusUpdate(BaseModel):
    order_id: str
    status: str
    details: Optional[str] = None