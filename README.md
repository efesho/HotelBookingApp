# Hotel Booking (maven-archetype-quickstart style)
Готовый сервис бронирования номеров: REST API + валидация + Basic Auth + Flyway + Postgres + тесты.
Структура проекта соответствует archetype-quickstart (`src/main/java`, `src/test/java`).

## Быстрый старт (Docker)
```bash
docker compose up --build
```
Доступ: Basic Auth  
- admin / adminpass (ROLE_ADMIN, ROLE_USER)  
- user / userpass (ROLE_USER)

## Сборка локально
```bash
mvn clean package
java -jar target/hotel-booking-quickstart-1.0.0.jar
```

## API (основное)
- POST /api/clients (ADMIN) — создать клиента (пароль шифруется BCrypt).
- GET /api/clients — список клиентов.
- GET /api/clients/{id}
- PUT /api/clients/{id} (ADMIN)
- DELETE /api/clients/{id} (ADMIN)

- POST /api/rooms (ADMIN)
- GET /api/rooms
- GET /api/rooms/{id}
- PUT /api/rooms/{id} (ADMIN)
- DELETE /api/rooms/{id} (ADMIN)
- GET /api/rooms/available?type=SINGLE&startDate=2030-10-01&endDate=2030-10-03

- POST /api/bookings
- GET /api/bookings
- GET /api/bookings/{id}
- PUT /api/bookings/{id}
- DELETE /api/bookings/{id} (ADMIN)
- GET /api/bookings/room/{roomId}
- POST /api/bookings/{id}/cancel  — отмена за ≥24ч до заезда (Europe/Zurich).
- POST /api/bookings/{id}/confirm — подтверждение бронирования (ADMIN).

## Коды ошибок
- 400 — валидация (например, неверный формат дат)
- 404 — ресурс не найден
- 409 — конфликт/пересечение бронирований

## БД
Схема мигрируется Flyway из `src/main/resources/db/migration/V1__init.sql`.
Диаграмма: см. `docs/db-schema.png`

## Тесты
- `RoomAvailabilityTest` — базовая проверка доступности комнат
- `BookingApiTest` — API-тест c MockMvc, проверка конфликта пересечений
Запуск:
```bash
mvn -Dspring.profiles.active=test test
```
