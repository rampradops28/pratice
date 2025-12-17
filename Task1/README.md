# Quarkus Simple Unsecured Services

This project demonstrates **basic, unsecured REST APIs** using **Quarkus**.
It is designed for beginners to understand routing, configuration, environment handling, and **JUnit testing** in Quarkus.

---

## 📌 Purpose of This Project

The goal of this implementation is to learn:

* How to create REST endpoints using JAX-RS
* How to return simple text and JSON responses
* How to read values from `application.properties`
* How to detect the active Quarkus environment (dev/test/prod)
* How to write **JUnit tests for every API**

No security and no database are used in this project.

---

## 🧱 Project Structure

```
src/main/java/org/example
 ├── HelloResource.java
 ├── EnvResource.java
 └── UnsecuredDataResource.java

src/test/java/org/example
 ├── HelloResourceTest.java
 ├── EnvResourceTest.java
 └── UnsecuredDataResourceTest.java
```

---

## ⚙️ Configuration

### application.properties

```properties
app.greeting=Hello from application config
```

This value is injected and returned by the config-based greeting API.

---

## 🚀 REST APIs

### 1️⃣ Basic Greeting API

**Endpoint**

```
GET /hello
```

**Description**
Returns a simple greeting to verify basic routing.

**Response**

```
Hello from Quarkus
```

---

### 2️⃣ Greeting from Configuration

**Endpoint**

```
GET /hello/config
```

**Description**
Returns a greeting message loaded from `application.properties`.

**Response**

```
Hello from application config
```

---

### 3️⃣ Environment Service

**Endpoint**

```
GET /env
```

**Description**
Returns the currently active Quarkus profile.

**Response Example**

```
dev
```

---

### 4️⃣ Unsecured Data Service

**Endpoint**

```
GET /unsecured-data
```

**Description**
Returns a simple list of strings as JSON.

**Response**

```json
["Apple", "Banana", "Orange"]
```

---

## 🧪 Testing

Each REST API has a corresponding **JUnit test** using:

* `@QuarkusTest`
* REST Assured
* Hamcrest matchers

### Test Coverage

| API             | Test File                 |
| --------------- | ------------------------- |
| /hello          | HelloResourceTest         |
| /hello/config   | HelloResourceTest         |
| /env            | EnvResourceTest           |
| /unsecured-data | UnsecuredDataResourceTest |

### What the Tests Validate

* Application starts correctly
* Endpoints are reachable
* HTTP status codes are correct
* Response content matches expectations

---

## ▶️ Running the Application

### Development Mode

```bash
./mvnw quarkus:dev
```

Application will start at:

```
http://localhost:8080
```

---

## ▶️ Running Tests

```bash
./mvnw test
```

All tests will run automatically in **test profile**.

---
 