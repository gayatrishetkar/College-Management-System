# College Management System

A Spring Boot application built using Spring Data JPA that demonstrates all major JPA entity relationships along with REST APIs for performing CRUD operations and dynamically managing associations between entities.

The project focuses on implementing real-world database relationships such as One-to-One, One-to-Many, Many-to-One, and Many-to-Many mappings.

## Features

- CRUD APIs for all entities.
- Complete implementation of JPA mappings.
- APIs to assign relationships between entities.
- Bidirectional entity mappings.
- RESTful API design.
- PostgreSQL database integration.
- Exception handling and validation.

---

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- REST APIs
- Lombok

---

## Entity Relationship Diagram

```
Professor
---------
id
title
subjects
students

          Many-to-Many
Professor <--------------> Student

Student
-------
id
name
professors
subjects

          Many-to-Many
Student <--------------> Subject

Subject
-------
id
title
professor
students

          Many-to-One
Subject ----------------> Professor


AdmissionRecord
---------------
id
fees
student

          One-to-One
AdmissionRecord --------> Student
```

---

## Database Relationships

| Relationship | Mapping |
|--------------|---------|
| Professor -> Student | Many-to-Many |
| Student -> Subject | Many-to-Many |
| Professor -> Subject | One-to-Many |
| Subject -> Professor | Many-to-One |
| Student -> AdmissionRecord | One-to-One |
| AdmissionRecord -> Student | One-to-One |

---

## CRUD APIs

### Professor APIs

```
POST    /professors
GET     /professors
GET     /professors/{id}
PUT     /professors/{id}
DELETE  /professors/{id}
```

### Student APIs

```
POST    /students
GET     /students
GET     /students/{id}
PUT     /students/{id}
DELETE  /students/{id}
```

### Subject APIs

```
POST    /subjects
GET     /subjects
GET     /subjects/{id}
PUT     /subjects/{id}
DELETE  /subjects/{id}
```

### Admission Record APIs

```
POST    /admissions
GET     /admissions
GET     /admissions/{id}
PUT     /admissions/{id}
DELETE  /admissions/{id}
```

---

## Relationship APIs

### Assign Student to Professor

```
PUT /professors/{professorId}/students/{studentId}
```

#### Example

```
PUT /professors/2/students/1
```

---

### Assign Subject to Student

```
PUT /subjects/{subjectId}/students/{studentId}
```

#### Example

```
PUT /subjects/4/students/1
```

---

### Additional Relationship APIs

Examples include:

```
Assign Professor to Subject

PUT /professors/{professorId}/subjects/{subjectId}


Assign Admission Record to Student

PUT /students/{studentId}/admissions/{admissionId}
```

(Modify according to your implementation.)

---

## Project Structure

```
src
|
|-- controller
|
|-- service
|
|-- repository
|
|-- entity
|
|-- dto
|
|-- exception
|
|-- config
|
|-- CollegeManagementApplication
```

---

## What I Learned

- Implementing all major JPA mappings.
- Managing bidirectional relationships in Spring Data JPA.
- Designing RESTful CRUD APIs.
- Handling entity associations through dedicated APIs.
- Working with Hibernate and PostgreSQL.
- Understanding cascading operations and fetch strategies.
- Building scalable layered architectures using Spring Boot.

---

## Future Improvements

- Swagger/OpenAPI documentation.
- Spring Security with JWT Authentication.
- Pagination and Sorting APIs.
- Docker support.
- Unit and Integration Testing.
- Role-based access control for Students and Professors.
