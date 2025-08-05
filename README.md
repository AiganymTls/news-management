# News Management System (Spring Boot)

Проект — это полнофункциональное CRUD-приложение для управления новостями, построенное на Java 17, Spring Boot и Gradle. Реализована многомодульная архитектура с разделением на слои: контроллеры, сервисы, репозитории и модели.

## Функциональные возможности

- Создание, обновление, удаление и получение новостей
- Работа с авторами, комментариями и тегами
- Валидация данных (длина заголовка, контента, даты в ISO 8601)
- Автоматическая генерация идентификаторов
- Пагинация
- Поддержка HATEOAS

## Технологии

- Java 17
- Spring Boot
- Spring Web, Spring Validation
- Hibernate (JPA)
- Gradle (multi-module)
- MapStruct или ModelMapper
- File-based эмуляция БД (resources)

## Архитектура проекта

```shell
news-management-spring/
│
├── module-main/
│
├── module-web/
│   └── Контроллеры (REST API)
│
├── module-service/
│   └── Бизнес-логика, маппинг DTO ↔ Entity
│
├── module-repository/
│   └── Работа с файлами и источниками данных
