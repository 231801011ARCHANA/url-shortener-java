URL Shortener Service (Java + Spring Boot)

# Overview

A backend application that converts long URLs into short links and redirects users to the original URL.

# Features

* Generate short URLs
* Redirect to original URL
* REST API implementation
* Database integration using JPA

# Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* H2 Database / MySQL

# API Endpoints

# POST /shorten

json
{
  "longUrl": "https://www.youtube.com/watch?v=vtPkZShrvXQ&list=PLu0W_9lII9agS67Uits0UnJyrYiXhDS6q"
}

# GET /{code}

Redirects to original URL

# Run the Project

mvn spring-boot:run

# Screenshots
<img width="1918" height="1018" alt="image" src="https://github.com/user-attachments/assets/bbd82ce7-b8e0-42a3-92b9-48bc1117a133" />
<img width="1588" height="1001" alt="image" src="https://github.com/user-attachments/assets/c442e7ef-4414-4b2e-9cef-baf52b523225" />
<img width="1597" height="1002" alt="image" src="https://github.com/user-attachments/assets/c7e282c5-0388-4f94-a87f-b52a0cc390ab" />
<img width="1918" height="968" alt="image" src="https://github.com/user-attachments/assets/effac0e0-aa33-4e82-81e3-949cb5ad51e5" />






