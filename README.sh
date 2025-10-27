# 💰📡 Crypto Monitor Backend (Spring WebFlux + MongoDB)

## 🚀 Descripción  
Este proyecto realiza **peticiones asíncronas** a una API de criptomonedas y guarda los resultados en **MongoDB** usando **Spring WebFlux**.  

Está diseñado para aprender y practicar programación **reactiva** en Java, incluyendo:  
- Flux.interval() para flujos continuos  
- WebClient para llamadas no bloqueantes  
- map, flatMap, onErrorResume  
- ReactiveMongoRepository para persistencia reactiva  

## ⚙️ Tecnologías utilizadas  
- ☕ Java 17+  
- 🌱 Spring Boot WebFlux  
- 🍃 MongoDB Reactivo  
- 🌀 Project Reactor  
- 🧩 Gradle  
- 🔒 spring-dotenv  

## 🗂️ Archivos principales  

.env
-----------------
MONGODB_URI=<tu cadena de conexión de MongoDB>

application.properties
-----------------
spring.application.name=crypto-monitor-backend <br/>
server.port=8080 <br/>
spring.data.mongodb.uri=${MONGODB_URI}

build.gradle
-----------------
implementation 'org.springframework.boot:spring-boot-starter-webflux' <br/>
implementation 'org.springframework.boot:spring-boot-starter-data-mongodb-reactive' <br/>
implementation 'me.paulschwarz:spring-dotenv:4.0.0'

## 📸 Vista del Proyecto

A continuación se muestra el resultado de la API consultada desde Postman y el registro guardado en MongoDB:

<p align="center">
  <img src="assets/postman.jpg" alt="Resultado en Postman" width="700">
  <br>
  <img src="assets/mongodb.jpg" alt="Resultado en MongoDB" width="700">
</p>

## 🧑‍💻 Autor  
Daniel Castañeda  
Proyecto educativo desarrollado con ❤️ usando Spring WebFlux + MongoDB
