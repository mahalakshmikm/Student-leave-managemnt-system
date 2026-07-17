# Student Leave Management System

A web-based Student Leave Management System developed using Spring Boot, Thymeleaf, MySQL, and Spring Data JPA. The application allows students to apply for leave, track leave status, and enables administrators to approve or reject leave requests.

---

## Features

### Student
- Apply for leave
- Enter student details
- Provide leave reason
- Select leave date
- Track leave status using student name

### Admin
- View all leave requests
- Approve leave requests
- Reject leave requests
- Manage leave applications

---

## Technologies Used

### Backend
- Java
- Spring Boot
- Spring MVC
- Spring Data JPA

### Frontend
- HTML
- CSS
- Thymeleaf

### Database
- MySQL

### Build Tool
- Maven

---

## Project Structure

```
src
│
├── controller
│   ├── LeaveController.java
│   └── WebController.java
│
├── entity
│   └── Leave.java
│
├── repository
│   └── LeaveRepository.java
│
├── service
│   ├── LeaveService.java
│   └── LeaveServiceImpl.java
│
├── templates
│   ├── index.html
│   ├── admin.html
│   ├── track.html
│   └── track-search.html
│
└── LeaveManagementApplication.java
```

---

## Database Table

### leave_request

| Column | Type |
|----------|------|
| id | BIGINT |
| student_name | VARCHAR |
| usn | VARCHAR |
| reason | VARCHAR |
| leave_date | VARCHAR |
| status | VARCHAR |

---

## API Endpoints

### Apply Leave

```
POST /leave/apply
```

### Get All Leaves

```
GET /leave/all
```

### Approve Leave

```
PUT /leave/approve/{id}
```

### Reject Leave

```
PUT /leave/reject/{id}
```

---

## Web Pages

| URL | Description |
|------|-------------|
| / | Home Page |
| /track-page | Search Leave Status |
| /track | Display Leave Status |
| /admin | Admin Dashboard |
| /approve/{id} | Approve Leave |
| /reject/{id} | Reject Leave |

---

## How to Run

### 1. Clone Repository

```bash
git clone https://github.com/yourusername/Student-Leave-Management-System.git
```

### 2. Open Project

Open in IntelliJ IDEA or Eclipse.

### 3. Configure Database

Update `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/leave_management
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 4. Run Application

Run

```
LeaveManagementApplication.java
```

Application starts at

```
http://localhost:8080
```

---

## Future Improvements

- Student Login
- Admin Login
- Faculty Approval
- Email Notification
- Leave History
- PDF Report Generation

---

## Author

**Mahalakshmi K M**

Computer Science Engineering Student

GSSS Institute of Engineering and Technology for Women

Mysuru


## License

This project is licensed under the MIT License.
