# Spring Boot 3.2.0 + Spring Security Demo

This project implements:

- `GET /hello` (requires authentication, returns `Hello World`)
- `POST /api/login` (username/password login API)

## Test Account

- username: `123456`
- password: `123456`

## API Details

### 1) Login API

- URL: `POST /api/login`
- Content-Type: `application/json`
- Body:

```json
{
  "username": "123456",
  "password": "123456"
}
```

- Success response: `200 OK`, body: `Login success`
- This endpoint creates a session (`JSESSIONID`).

### 2) HelloWorld API

- URL: `GET /hello`
- Requires authentication.
- Success response: `200 OK`, body: `Hello World`

