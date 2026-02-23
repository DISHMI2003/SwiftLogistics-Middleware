import asyncio
import logging
from ...adapters import cms_soap, ros_rest, wms_tcp
from ...messaging.rabbitmq import publish_update
from ..main import order_statuses
from ...models import OrderStatusUpdate

logger = logging.getLogger(__name__)

async def process_order(order_id: str, order_data):
    try:
        order_statuses[order_id] = {"status": "RECEIVED", "details": "Order received"}
        
        # Step 1: Call legacy CMS (SOAP simulation)
        cms_result = await cms_soap.call_cms(order_data)
        logger.info(f"CMS result: {cms_result}")
        order_statuses[order_id]["status"] = "CMS_PROCESSED"

        # Step 2: Call Route Optimization (REST)
        ros_result = await ros_rest.call_ros(order_data)
        logger.info(f"ROS result: {ros_result}")
        order_statuses[order_id]["status"] = "ROUTE_PLANNED"

        # Step 3: Notify Warehouse (TCP)
        wms_result = await wms_tcp.send_to_wms(order_id, order_data)
        logger.info(f"WMS result: {wms_result}")
        order_statuses[order_id]["status"] = "WMS_NOTIFIED"

        # Publish final success
        await publish_update(order_id, "READY_FOR_DELIVERY", "All systems processed")

    except Exception as e:
        logger.error(f"Order {order_id} failed: {e}")
        order_statuses[order_id]["status"] = "FAILED"
        await publish_update(order_id, "FAILED", str(e))