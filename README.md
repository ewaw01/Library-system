# Library System
Система управления библиотекой с веб-интерфейсом на Thymeleaf.

## Технологии
- Java 21
- Spring Boot
- Spring Data JPA
- Thymeleaf
- PostgreSQL
- Maven

## Что умеет
- CRUD операции с книгами (добавление, просмотр, редактирование, удаление)
- Пагинация и фильтрация по автору, языку, загрузившему пользователю
- REST API + веб-интерфейс на Thymeleaf
- Валидация данных и глобальная обработка ошибок

## Запуск
- git clone https://github.com/ewaw01/Library-system.git
- cd Library-system
- Создать БД: CREATE DATABASE library_db;
- ./mvnw spring-boot:run

## API (базовый URL: /api/books)
* POST /add - добавить книгу
* GET / - список книг (пагинация, фильтры)
* PUT /update/{id} - обновить книгу
* DELETE /delete/{id} - удалить книгу
