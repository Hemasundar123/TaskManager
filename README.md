\# Task Manager Microservices 🚀



A microservices-based \*\*Task Management Application\*\* built using \*\*Spring Boot, Docker, and MySQL\*\*.  

The project runs fully on \*\*localhost\*\* and demonstrates:



\- Microservices architecture

\- API Gateway pattern

\- Service-to-service communication

\- Database-per-service pattern

\- Docker containerization



This project is built for \*\*learning and portfolio purposes\*\*.



---



\## 🏗️ Architecture Overview



Client → API Gateway → Auth Service

Client → API Gateway → User Service

Client → API Gateway → Task Service



Each service → its own MySQL database





\## 🧩 Microservices



| Service | Port | Description |

|--------|------|-------------|

| API Gateway | 8080 | Entry point for all requests |

| Auth Service | 8081 | Login \& registration |

| User Service | 8082 | User profile management |

| Task Service | 8083 | Task CRUD operations |



---



\## 🛠️ Tech Stack



\- Java 21

\- Spring Boot 3

\- Spring Cloud Gateway

\- Spring Data JPA

\- MySQL

\- Docker \& Docker Compose



---



\## ▶️ How to Run (Local Docker – Recommended)



\#### 1️⃣ Start all services



docker-compose up -d



\#### 2️⃣ Stop services



docker-compose down



---



\## 🌐 Base URLs (via Gateway – localhost)



http://localhost:8080/auth



http://localhost:8080/user



http://localhost:8080/task





---



\## 📡 API Endpoints



\### 🔐 Auth Service



| Method | Endpoint | Description |

|--------|----------|-------------|

| POST | /auth/register | Register |

| POST | /auth/login | Login |



---



\### 👤 User Service



| Method | Endpoint |

|--------|----------|

| GET | /user |

| GET | /user/{id} |

| POST | /user |

| PUT | /user/{id} |

| DELETE | /user/{id} |



---



\### ✅ Task Service



| Method | Endpoint |

|--------|----------|

| GET | /task |

| POST | /task |

| GET | /task/{id} |

| PUT | /task/{id} |

| DELETE | /task/{id} |

| GET | /task/user/{userId} |



---



\## 🧪 Example Requests (curl)



\### Register User



POST http://localhost:8080/auth/register



\### Create Task



POST http://localhost:8080/task



---



\## 📁 Project Structure (high level)



taskmanager/

api-gateway/

auth-service/

user-service/

task-service/

docker-compose.yml



---



\## 🎓 What this project demonstrates



\- Microservices design

\- Gateway routing

\- REST API design

\- Database-per-service pattern

\- Docker-based deployment

\- Clean layered architecture



---



\## 📌 Status



✔️ Localhost project  

✔️ Educational / portfolio  

❌ Not production security  



---



\## Pending-Work



* Should create Notification-Service.
* creating Frontend with basic html (or) React.
* Autoscaling and persistence should be Done.



---



\## 🧑‍💻 Author



\*\*Mikey\*\*











