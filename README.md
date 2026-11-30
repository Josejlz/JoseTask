# JoseFlow

JoseFlow es un proyecto creado principalmente para aprender acerca del desarrollo con Spring Boot, y continuar aprendiendo del desarollo backend. Anteriormente, ya había hecho proyectos con java, y de backend con el framework .NET, pero aún no backend en java.

## ¿Qué es JoseFlow? 

Es un administrador de tareas, estilo Trello o Jira, en una dimensión mas pequeña, siempre con el fin de aprender. 

## Estado actual

Se esta comenzando con el backend, actualmente funciona y tiene algunos endpoints funcionales, los cuales se pueden probar en Postman o de otras formas. Personalmente, los he probado con un archivo http desde Intellij Idea y Postman.

El backend inlcuye también pruebas de repositorio con Junit y @DataJpatest, las cuales se pueden encontrar en la subcarpeta src/test/...

## ¿Qué esperar en el futuro?

* El backend terminado, por supuesto. 
* Un frontend, aún no he pensado cual usar, pero será web para también aprender del desarrollo frontend. 
* Posiblemente una aplicacion de escritorio, desde la cual también se puedan hacer consultas (se verá después). 

## Endpoints planeados del backend

| Recurso | Endpoints | Estado |
| ------- | --------- | ------ |
| Users | POST /api/users, GET /api/users/{id}, GET /api/users | Listo | 
| Projects |  POST /api/projects, GET /api/projects, GET /api/projects/{id}, PUT /api/projects/{id}, DELETE /api/projects/{id} | En Progreso |
| Tasks | POST /api/projects/{id}/tasks, GET /api/projects/{id}/tasks, GET /api/tasks/{id}, PUT /api/tasks/{id}, PATCH /api/tasks/{id}/status, DELETE /api/tasks/{id} | En Progreso |

## ¿Cómo correrlo?

### Backend

Previo a correrlo, se deberá contar con el jdk 25 o superior.

Dentro de la carpeta Backend:

``` bash
   ./mvnw spring-boot:run
```

A la hora de estar levantado, se puede comenzar a  interactuar con la API. Se puede usar tanto archivos http, como consultas desde Postman u otra aplicacion. Dentro de la carpeta Backend, ya hay un archivo llamado `requests.http`, pero se puede modificar o crear otro. 

También, se puede abrir desde el navegador `http://localhost:8080/h2-console`, con el JDBC URL `jdbc:h2:mem:joseflow` y username `sa`, para poder ver la base de datos. 


