# README.md

## TimeTrack Application - Docker Setup

This guide explains how to run the **TimeTrack** application and its PostgreSQL database using **Docker Compose**.

---

### **1. Prerequisites**

Make sure you have the following installed:

* [Docker](https://www.docker.com/products/docker-desktop)

---

### **2. Build and Run the Application**

The project already includes a valid `Dockerfile` and `docker-compose.yml` file.

To build and start the containers, run:

```bash
docker compose up --build -d
```

This will:

* Build the application image using the existing Dockerfile
* Start PostgreSQL and the application as defined in the docker-compose configuration

To stop the containers:

```bash
docker compose down
```

---

### **3. Access the Application**

Once the containers are running, open your browser and navigate to:

```
http://localhost:8080
```

#### **Swagger UI**

To explore the API documentation, go to:

```
http://localhost:8080/swagger-ui/index.html
```

---

### **4. Database Connection Info**

| Property | Value                         |
| -------- |-------------------------------|
| Host     | postgres                      |
| Port     | 5432 (mapped to 5432 locally) |
| Database | collen                        |
| Username | postgres                      |
| Password | postgres                      |

---

### **5. Useful Docker Commands**

* View logs:

  ```bash
  docker compose logs -f
  ```
* Restart services:

  ```bash
  docker compose restart
  ```
* Remove containers and volumes:

  ```bash
  docker compose down -v
  ```

---

**Author:** Godfrey Timba
**Project:** TimeTrack
**Database:** PostgreSQL (Dockerized)
**Port:** 8080
**Swagger UI:** [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)
