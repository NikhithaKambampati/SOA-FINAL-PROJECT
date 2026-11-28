# EduPulse Postman requests
Base URL: `http://localhost:8080`

## 1. Login
`POST /api/auth/login` — no token required.
```json
{"username":"admin","password":"admin123"}
```
Copy `access_token` from the response. For the remaining requests, choose Authorization > Bearer Token and paste it.

## 2. Students
- `POST /api/students` — `{"name":"Asha","studentClass":"BTech CSE","section":"A"}`
- `GET /api/students`
- `GET /api/students/1`
- `PUT /api/students/1` — `{"name":"Asha R","studentClass":"BTech CSE","section":"A"}`
- `DELETE /api/students/1`

## 3. Attendance
- `POST /api/attendance` — `{"studentId":1,"date":"2026-10-29","status":"PRESENT"}`
- `GET /api/attendance`
- `GET /api/attendance/student/1`
- `PUT /api/attendance/1` — `{"date":"2026-10-29","status":"ABSENT"}`
- `DELETE /api/attendance/1`

## 4. Results
- `POST /api/results` — `{"studentId":1,"subject":"Mathematics","marks":88}`
- `GET /api/results`
- `GET /api/results/student/1`
- `GET /api/results/1/grade`
- `PUT /api/results/1` — `{"studentId":1,"subject":"Mathematics","marks":91}`
- `DELETE /api/results/1`
