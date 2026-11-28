EDUPULSE PROJECT — CLEANED STARTER ZIP
======================================
Project 31: Student Information & Academic Performance Management Platform
Six Spring Boot applications; Java 21; PostgreSQL; Eureka; Spring Cloud Gateway; JWT.

APPLICATIONS / PORTS
1. Eureka Server       8761
2. Auth Service        8001
3. Student Service     8081
4. Attendance Service  8082
5. Result Service      8083
6. API Gateway         8080

IMPORTANT: LOCAL DATABASE SETUP
1. Ensure PostgreSQL is running on localhost:5432.
2. Create a database named edupulse (run database-setup.sql, or CREATE DATABASE edupulse;).
3. The three database services default to PostgreSQL username postgres and password postgres.
   If your PostgreSQL password is different, update spring.datasource.password in ALL THREE files:
   student-service/src/main/resources/application.properties
   attendance-service/src/main/resources/application.properties
   result-service/src/main/resources/application.properties
   Alternatively set Windows environment variable EDUPULSE_DB_PASSWORD to your real password before launching Eclipse.
4. If your PostgreSQL username differs, change spring.datasource.username in all three files too.
5. Hibernate creates/updates tables automatically. The database must exist before services start.

IMPORT INTO ECLIPSE
1. Extract this ZIP into a normal folder, e.g. C:\EduPulse_Project_Clean.
2. Eclipse > File > Import > Maven > Existing Maven Projects > Next.
3. Browse to the extracted EduPulse_Project folder (the folder with root pom.xml).
4. Select root pom.xml > Finish. Wait for Maven downloads (internet required first time).
5. Use JDK 21. If needed: right-click root project > Maven > Update Project.

START ORDER
Run each class with Run As > Java Application:
1. eureka-server/.../EurekaServerApplication.java
2. auth-service/.../AuthServiceApplication.java
3. student-service/.../StudentServiceApplication.java
4. attendance-service/.../AttendanceServiceApplication.java
5. result-service/.../ResultServiceApplication.java
6. api-gateway/.../ApiGatewayApplication.java
Wait for each console to show Started. Keep all six running.
Eureka dashboard: http://localhost:8761

POSTMAN — USE THESE GATEWAY ROUTES
A) Login (no bearer token required)
POST http://localhost:8080/api/auth/login
Body > raw > JSON:
{"username":"admin","password":"admin123"}
OR
{"username":"faculty","password":"faculty123"}
Expected: 200 OK with access_token. Copy the access_token value.
If login returns 401, check username/password spelling. If it returns 500, inspect Auth Service Console.

B) For protected calls, Authorization > Bearer Token > paste access_token.
Add Content-Type: application/json for JSON requests.

Student APIs:
POST   http://localhost:8080/api/students
Body: {"name":"Asha","studentClass":"BTech CSE","section":"A"}
GET    http://localhost:8080/api/students
GET    http://localhost:8080/api/students/1
PUT    http://localhost:8080/api/students/1
Body: {"name":"Asha R","studentClass":"BTech CSE","section":"A"}
DELETE http://localhost:8080/api/students/1

Attendance APIs:
POST   http://localhost:8080/api/attendance
Body: {"studentId":1,"date":"2026-10-29","status":"PRESENT"}
GET    http://localhost:8080/api/attendance
GET    http://localhost:8080/api/attendance/student/1
PUT    http://localhost:8080/api/attendance/1
Body: {"date":"2026-10-29","status":"ABSENT"}
DELETE http://localhost:8080/api/attendance/1
Status must be PRESENT or ABSENT. Student ID must exist first. For local beginner testing,
Attendance and Result call Student Service at localhost:8081.

Result APIs:
POST   http://localhost:8080/api/results
Body: {"studentId":1,"subject":"Mathematics","marks":88}
GET    http://localhost:8080/api/results
GET    http://localhost:8080/api/results/student/1
GET    http://localhost:8080/api/results/1/grade
PUT    http://localhost:8080/api/results/1
Body: {"studentId":1,"subject":"Mathematics","marks":91}
DELETE http://localhost:8080/api/results/1
Grade rule: 90+ A+, 80-89 A, 70-79 B, 60-69 C, 50-59 D, below 50 F.

TROUBLESHOOTING
- DB connection error: PostgreSQL must be running; database edupulse and password must match.
- Port already in use: stop the old app in Eclipse before restarting it.
- 401: login again and paste access_token in Authorization > Bearer Token.
- 400 when recording attendance/result: verify student ID exists and request JSON/status/marks.
- 503: wait for services to register at http://localhost:8761; verify all services are running.
- 404: use the exact /api/... gateway paths above.
- If dependencies fail to download, connect to internet and Maven > Update Project.

DEMO ONLY
Demo accounts and JWT signing key are for coursework only, not production.

LOAD BALANCING DEMO
Gateway uses Eureka and lb:// service names. To run a second instance, create another Eclipse Run Configuration
and add VM argument -Dserver.port=8091 (make sure the service name stays the same). Do not use a port already occupied.
