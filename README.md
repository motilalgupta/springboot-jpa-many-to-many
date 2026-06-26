# Spring Boot JPA Many-to-Many Mapping

## Overview

This project demonstrates the implementation of a Many-to-Many relationship using Spring Boot, Spring Data JPA, and MySQL.

### Relationship

* One Student can enroll in many Courses.
* One Course can have many Students.

## Technologies Used

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* Maven

## Entity Mapping

### Student Entity

```java
@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
        name = "student_course",
        joinColumns = @JoinColumn(name = "student_id"),
        inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    @JsonIgnoreProperties("students")
    private List<Course> courses;
}
```

### Course Entity

```java
@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @ManyToMany(mappedBy = "courses")
    @JsonIgnoreProperties("courses")
    private List<Student> students;
}
```

## Why JsonIgnoreProperties?

Without `@JsonIgnoreProperties`, Spring Boot may go into an infinite loop while converting objects to JSON.

Example:

```text
Student
  -> Courses
      -> Students
          -> Courses
              -> Students
```

This causes:

```text
StackOverflowError
```

To prevent recursive serialization:

```java
@JsonIgnoreProperties("students")
private List<Course> courses;
```

```java
@JsonIgnoreProperties("courses")
private List<Student> students;
```

## Database Tables

### student

| id | name |
| -- | ---- |

### course

| id | title |
| -- | ----- |

### student_course

| student_id | course_id |
| ---------- | --------- |

## Sample JSON

### Create Student with Courses

```json
{
  "name": "Motilal",
  "courses": [
    {
      "title": "Java"
    },
    {
      "title": "Spring Boot"
    }
  ]
}
```

### Response

```json
{
  "id": 1,
  "name": "Motilal",
  "courses": [
    {
      "id": 1,
      "title": "Java"
    },
    {
      "id": 2,
      "title": "Spring Boot"
    }
  ]
}
```

## API Endpoints

### Create Student

```http
POST /students
```

### Get All Students

```http
GET /students
```

### Create Course

```http
POST /courses
```

### Get All Courses

```http
GET /courses
```

## Learning Outcomes

* Many-to-Many Mapping
* Join Table Creation
* Bidirectional Relationships
* JsonIgnoreProperties Usage
* Cascade Operations
* Spring Data JPA Repositories

## Author

Motilal Gupta
