# Spring Boot – Request Binding & API Versioning

A hands-on Spring Boot project for practicing how HTTP requests are bound to controller methods in **Spring MVC**, and the different ways to **version a REST API** (classic approaches and the new native support in Spring Framework 7).

## Tech Stack

| Component | Version |
|-----------|---------|
| Java | 21 |
| Spring Boot | 4.2.0 |
| Spring Framework | 7.x |
| Build tool | Maven (wrapper included) |
| Starter | `spring-boot-starter-webmvc` |

## What's Covered

- `@PathVariable`: single, multiple, optional, custom-named, and `Map<String,String>` binding
- `@RequestParam`: required, optional with `defaultValue`, and custom-named parameters
- `@RequestHeader`: single header, `Map<String,String>`, and `HttpHeaders`
- `@RequestBody`: binding JSON to a Java `record` DTO
- `ResponseEntity`: controlling status code, headers and body
- **API versioning**
  - Legacy approaches: URI path, query param, request header, media type
  - Spring 7 native versioning with `ApiVersionConfigurer` and `@GetMapping(version = "...")`

## Project Structure

```
backend
├── pom.xml
└── src/main/java/com/gavaskar/backend
    ├── BackendApplication.java
    ├── config
    │   └── WebConfig.java                  # ApiVersionConfigurer (Spring 7)
    ├── controller
    │   ├── DemoController.java             # Basic GET endpoint
    │   ├── DummyController.java            # Request binding examples
    │   ├── LegacyVersionController.java    # Traditional versioning strategies
    │   └── VersionController.java          # Spring 7 native versioning
    └── dto
        └── UserRequestDTO.java             # record(name, email, gender)
```

## Getting Started

### Prerequisites
- JDK 21+
- Maven 3.6+ (or use the included `mvnw` wrapper)

### Run

```bash
# Linux / macOS
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

The app starts on **http://localhost:8080** by default. To change the port or add a context path, use `server.port` / `server.servlet.context-path` in `src/main/resources/application.properties`.

## API Endpoints

### 1. Basic

| Method | URL | Description |
|--------|-----|-------------|
| GET | `/api/v1/demo/home` | Returns a welcome JSON message |

### 2. `@PathVariable`

| Method | URL | Concept |
|--------|-----|---------|
| GET | `/api/dummy/users/{userId}` | Optional path variable (one handler, two URL patterns) |
| GET | `/api/dummy/users/{userId}/posts/{postId}` | Same handler with the optional `postId` supplied |
| GET | `/api/v2/dummy/users/{userId}` | Custom variable name: `@PathVariable(name = "userId") String customerId` |
| GET | `/api/v3/dummy/users/{userId}` | Standard mandatory path variable |
| GET | `/api/v2/dummy/users/{userId}/posts/{postId}` | Multiple variables collected into `Map<String,String>` |

### 3. `@RequestParam`

| Method | URL | Concept |
|--------|-----|---------|
| GET | `/api/dummy/users?name=Gavaskar&gender=M` | Required query params |
| GET | `/api/dummy/v2/users?name=Gavaskar` | Optional param with `defaultValue = "Male"` |
| GET | `/api/dummy/v3/users?name=Gavaskar&gender=M` | Custom param names mapped to different Java variable names |

### 4. `@RequestHeader`

| Method | URL | Concept |
|--------|-----|---------|
| GET | `/headers` | Single headers (`User-Agent`, optional `User-Location` with default `Hyderabad`) |
| GET | `/headers/map` | All headers as `Map<String,String>` |
| GET | `/headers/http-headers` | All headers as Spring's `HttpHeaders` |

### 5. `@RequestBody` and `ResponseEntity`

| Method | URL | Concept |
|--------|-----|---------|
| POST | `/api/dummy/users` | `@RequestBody` binds JSON to `UserRequestDTO` |
| POST | `/api/v2/users` | Returns `ResponseEntity` with status **201 Created** |

Sample request body:

```json
{
  "name": "Gavaskar",
  "email": "gavaskar@example.com",
  "gender": "Male"
}
```

### 6. API Versioning: Legacy Approaches

Base path: `/api/legacy/versions`

| Strategy | Request | Response |
|----------|---------|----------|
| URI path | `GET /api/legacy/versions/v1` (also `""` and `/`) | Version 1.0.0 |
| URI path | `GET /api/legacy/versions/v2` | Version 2.0.0 |
| Query param | `GET /api/legacy/versions?version=1` | Version 1.0.0 |
| Query param | `GET /api/legacy/versions?version=2` | Version 2.0.0 |
| Header | `GET /api/legacy/versions` with header `X-API-VERSION: 1` | Version 1.0.0 |
| Header | `GET /api/legacy/versions` with header `X-API-VERSION: 2` | Version 2.0.0 |
| Media type | `GET /api/legacy/versions` with `Accept: application/vnd.myapp.v1+json` | Version 1.0.0 |
| Media type | `GET /api/legacy/versions` with `Accept: application/vnd.myapp.v2+json` | Version 2.0.0 |

Each strategy is selected with attributes on the mapping annotation (`params`, `headers`, `produces`) or the URL itself.

### 7. API Versioning: Spring 7 Native Support

Base path: `/api/versions`

Versioning is configured centrally in `WebConfig`:

```java
@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void configureApiVersioning(ApiVersionConfigurer configurer) {
        configurer.useQueryParam("version")
                  .addSupportedVersions("1.0", "2.0", "3.0");
    }
}
```

Controllers then declare the version directly on the mapping:

```java
@GetMapping(version = "1.0")    // exactly 1.0
@GetMapping(version = "2.0+")   // 2.0 and above (baseline version)
```

| Request | Response |
|---------|----------|
| `GET /api/versions?version=1.0` | Response from version API 1.0.0 |
| `GET /api/versions?version=2.0` | Response from version API 2.0.0 |
| `GET /api/versions?version=3.0` | Falls back to the `2.0+` handler |
| `GET /api/versions?version=9.0` | Rejected (unsupported version) |

Other resolution strategies are available on `ApiVersionConfigurer`:

| Strategy | Configuration |
|----------|---------------|
| Query parameter (**used**) | `configurer.useQueryParam("version")` |
| URL path segment (in code, commented) | `configurer.usePathSegment(2)`, with the mapping `/api/versions/{v}` |
| Request header | `configurer.useRequestHeader("X-API-Version")` |
| Media type parameter | `configurer.useMediaTypeParameter(...)` |

> Switch strategies by changing only `WebConfig`; the controllers stay the same.

## Testing the APIs

Use **Postman**, the IntelliJ HTTP client, or `curl`:

```bash
# Path variable
curl http://localhost:8080/api/dummy/users/101/posts/5

# Query params
curl "http://localhost:8080/api/dummy/users?name=Gavaskar&gender=M"

# Header
curl -H "User-Location: Karimnagar" http://localhost:8080/headers

# POST with JSON body
curl -X POST http://localhost:8080/api/v2/users \
  -H "Content-Type: application/json" \
  -d '{"name":"Gavaskar","email":"gavaskar@example.com","gender":"Male"}'

# Legacy header versioning
curl -H "X-API-VERSION: 2" http://localhost:8080/api/legacy/versions

# Legacy media type versioning
curl -H "Accept: application/vnd.myapp.v2+json" http://localhost:8080/api/legacy/versions

# Spring 7 native versioning (query param)
curl "http://localhost:8080/api/versions?version=2.0"
```

## Key Takeaways

- Use `@PathVariable` to identify a resource, `@RequestParam` to filter or modify a request, and `@RequestBody` to send structured data.
- Prefer a DTO (here a Java `record`) over loose maps for request bodies.
- Use `Map<String,String>` binding only for many or dynamic values; it loses type safety.
- `ResponseEntity` gives full control over status, headers and body.
- Spring 7's built-in API versioning keeps the version logic in one configuration class instead of scattering `params`/`headers`/`produces` across controllers.

## Ideas to Extend

- Bind the whole HTTP request with `RequestEntity<T>`
- Add bean validation (`@Valid`, `spring-boot-starter-validation`)
- Add global exception handling with `@RestControllerAdvice`
- Add integration tests with `MockMvc`

## License

This project is for learning purposes. Feel free to use and modify it.
