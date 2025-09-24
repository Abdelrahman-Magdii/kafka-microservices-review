# Order & Payed Microservices with Kafka

This project demonstrates a simple **event-driven microservices architecture** using **Spring Boot** and **Apache Kafka**.
It contains two services:

* **Order Service** → Produces messages (orders) to Kafka.
* **Payed Service** → Consumes messages (orders) from Kafka.

Kafka is managed using **Docker Compose** with **Zookeeper**.

---

## 🏗 Project Structure

```
.
├── order-service
│   ├── src/main/java/com/spring/order_service
│   │   ├── controller/orderController.java
│   │   └── service/ProducerService.java
│   └── application.properties
│
├── payed-service
│   ├── src/main/java/com/spring/payed_service
│   │   └── service/ConsumerService.java
│   └── application.properties
│
├── docker-compose.yml
└── README.md
```

---

## ⚙️ Configuration

### **Order Service (Producer)**

`application.properties`:

```properties
spring.application.name=order-service
server.port=9090
spring.kafka.bootstrap-servers=localhost:9092
kafka.topic=test
```

### **Payed Service (Consumer)**

`application.properties`:

```properties
spring.application.name=payed-service
spring.kafka.bootstrap-servers=localhost:9092
kafka.topic=test
spring.kafka.consumer.group-id=group-1
```

---

## 🐳 Running Kafka with Docker

Make sure you have **Docker** and **Docker Compose** installed.
Start **Kafka & Zookeeper** with:

```bash
docker-compose up -d
```

This will start:

* Zookeeper → `localhost:2181`
* Kafka Broker → `localhost:9092`

---

## ▶️ Running the Services

1. Start **Order Service**:

   ```bash
   cd order-service
   mvn spring-boot:run
   ```

   Runs on `http://localhost:9090`

2. Start **Payed Service**:

   ```bash
   cd payed-service
   mvn spring-boot:run
   ```

---

## 📦 API Endpoints

### **Create Order**

**Request:**

```http
GET http://localhost:9090/api/create/order?name=Phone&price=1200
```

**Response (from Order Service):**

```json
{
  "Phone": 1200
}
```

**Logs (from Payed Service):**

```
Payed Success With order price {Phone=1200}
```

---

## ✅ How It Works

1. The **Order Service** sends a message (`order`) to Kafka topic `test`.
2. The **Payed Service** listens to the same topic (`test`) and consumes the message.
3. Once consumed, the Payed Service logs the payment confirmation with order details.

---

## 🛠 Tech Stack

* **Java 17+**
* **Spring Boot 3+**
* **Spring Kafka**
* **Apache Kafka**
* **Docker & Docker Compose**


