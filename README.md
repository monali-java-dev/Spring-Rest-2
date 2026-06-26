# Spring REST API with Spring Boot, JPA & MySQL

## 📌 Project Overview

This project demonstrates a complete **Spring Boot REST API** application using **Spring Data JPA** and **MySQL Database**.

## It performs CRUD operations on Product data and includes **DTO**, **Validation**, **Exception Handling**, **Repository Layer**, and **Service Layer** implementation following the layered architecture.

## 🚀 Features

* Create Product
* Get Product by ID
* Get All Products
* Get Product by Name
* Get Products by Category
* Update Product
* Delete Product
* DTO Implementation
* Bean Validation
* Global Exception Handling
* Custom Exception
* MySQL Database Integration

---

## 🛠 Technologies Used

* Java
* Spring Boot
* Spring Web
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* Lombok
* Postman
* Eclipse IDE
* Git
* GitHub

---

## 📂 Project Structure

```text
src
 └── main
      ├── controller (REST Controller)
      ├── dto
      ├── entity
      ├── exception
      ├── repository
      ├── service
      ├── service.impl
      ├── resources
      │      └── application.properties
      └── SpringRest2Application.java
```

---

## 📌 REST APIs

| Method | Endpoint                     | Description                |
| ------ | ---------------------------- | -------------------------- |
| POST   | /api/v1/save                 | Save Product               |
| GET    | /api/v1/products             | Get All Products           |
| GET    | /api/v1/product/{id}         | Get Product By ID          |
| GET    | /api/v1/byname?name=         | Search Product By Name     |
| GET    | /api/v1/bycategory?category= | Search Product By Category |
| PUT    | /api/v1/update/{id}          | Update Product             |
| DELETE | /api/v1/delete/{id}          | Delete Product             |

---

## 🗄 Database

* MySQL Database
* Spring Data JPA
* Hibernate ORM
* Automatic Table Update using Hibernate

---

## 📚 Concepts Covered

* REST API
* CRUD Operations
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* DTO (Data Transfer Object)
* Bean Validation
* Repository Pattern
* Service Layer
* Layered Architecture
* Exception Handling
* ResponseEntity
* PathVariable
* RequestParam

---

## ▶️ How to Run

1. Clone the repository.
2. Open the project in Eclipse or IntelliJ IDEA.
3. Configure MySQL in `application.properties`.
4. Update Maven dependencies.
5. Run the Spring Boot application.
6. Test APIs using Postman.

---

## 📦 Dependencies

* Spring Boot Starter Web
* Spring Boot Starter Data JPA
* MySQL Connector
* Spring Validation
* Lombok

---

## 📸 Sample API

### Save Product

```http
POST /api/v1/save
```

### Get Product

```http
GET /api/v1/product/1
```

### Update Product

```http
PUT /api/v1/update/1
```

### Delete Product

```http
DELETE /api/v1/delete/1
```

---

## 👩‍💻 Author

**Monali Babasaheb Palve**
