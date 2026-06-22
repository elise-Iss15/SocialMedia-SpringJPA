# Social Media Platform API

## Overview

This project is a Spring Boot REST API for a professional social media platform. The system allows authors to create profiles and publish posts. Each post must be associated with an existing author.

## Features

### Author Management

* Create a new author
* Get author by ID, username, or email
* View all authors
* View authors created within a specific period
* Update author profile information
* Add or update author bio
* Delete an author

### Post Management

* Create a post for an existing author
* View all posts
* Get a post by ID
* View posts created by a specific author
* Update post title and content
* Delete posts by ID, author, or period

## Technologies Used

* Java
* Spring Boot
* Spring Data JPA
* Lombok
* Hibernate Validation
* Postgresql
* Maven

## Project Structure

* Model (Entity) Layer
* DTO Layer
* Repository Layer
* Service Layer
* Controller Layer

## Validation Rules

### Author

* Full name must contain at least 5 characters
* Username cannot be blank and must be unique
* Email must be valid

### Post

* Title must be between 10 and 100 characters
* Content must be between 50 and 2000 characters
* Visibility cannot be null

## Running the Project

1. Clone the repository
2. Configure the database connection in `application.properties`
3. Run the application using Maven:

```bash
mvn spring-boot:run
```

4. Test the API using Postman or any REST client.

## Author
 -elise-Iss15

Developed as part of the DTOs, Lombok, CRUD Operations, Business Logic, and Validation module assignment.
