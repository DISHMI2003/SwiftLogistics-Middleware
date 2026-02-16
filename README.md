echo "# SwiftLogistics Middleware Prototype" > README.md
echo "## Team Members" >> README.md
echo "- Member 1: Order Service + Camel" >> README.md
echo "- Member 2: Mock CMS" >> README.md
echo "- Member 3: Mock ROS + Kafka" >> README.md
echo "- Member 4: UI + Diagram Help" >> README.md
echo "- Member 5: Diagrams + Doc Help" >> README.md
echo "- Member 6: Coordination + Report" >> README.md

## Running the Full Prototype (All Services in Docker)

1. Switch to my branch:
   ```bash
   git checkout 23000295
   git pull origin 23000295
   ## Inter-Service Connectivity Tests (Completed)

From host (PowerShell):
- curl http://postgres:5432 → fails (name not resolved – correct isolation)
- curl http://mock-cms:8081 → fails (name not resolved – correct)

From inside order-service container:
- curl telnet://postgres:5432 → Connected
- curl telnet://kafka:9092 → Connected
- curl http://mock-cms:8081 → returns HTML ("Mock CMS is running!")
- Same for mock-ros:8082 and mock-wms:8083