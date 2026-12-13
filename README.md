# Spring & Hibernate Demos

![Java](https://img.shields.io/badge/Java-17-ED8B00)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.1.0-6DB33F)
![CI](https://github.com/tastangh/springdemos/actions/workflows/ci.yml/badge.svg)
![License](https://img.shields.io/badge/License-Unlicensed-lightgrey)

A multi-module Java repository progressing from Core Spring IoC (XML and annotation-based dependency injection) and standalone Hibernate ORM configuration to layered Spring Boot 3.1.0 REST APIs backed by JPA/Hibernate and MySQL.

## Layered Architecture (`hibernateAndJpa` / `hibernateAndJpa2`)

```mermaid
flowchart LR
    A["restapi<br/>CityController (@RestController)"] --> B["business<br/>ICityService / CityManager"]
    B --> C["dataaccess<br/>ICityDal / HibernateCityDal"]
    C --> D["entities & MySQL<br/>City (@Entity) -> world DB"]
```

## Modules Overview

| Module | Path | Stack / Build Tool | Key Concepts & Components |
| :--- | :--- | :--- | :--- |
| Spring IoC (XML) | [`springIntro`](springIntro/) | Spring `5.1.5.RELEASE` (Eclipse) | XML bean wiring (`applicationContext.xml`), setter/constructor DI, property placeholder (`values.properties`), `ICustomerDal` / `CustomerManager` |
| Spring IoC (Annotations) | [`springDemoIoCAnnotation`](springDemoIoCAnnotation/) | Spring `5.1.5.RELEASE` (Eclipse) | Java-based `@Configuration` (`IocConfig`), `@ComponentScan`, `@Value` injection, `ICustomerService` / `ICustomerDal` |
| Hibernate Standalone | [`hibernateDemo`](hibernateDemo/) | Hibernate `5.4.1.Final` (Eclipse) | Standalone `hibernate.cfg.xml` configuration targeting local MySQL `world` schema (no `.java` classes yet) |
| Spring Boot REST Intro | [`springBootDemo`](springBootDemo/) | Spring Boot `3.1.0` / Java `17` (Maven) | Basic `@RestController` (`ProductsController`) exposing `GET /` and `GET /products` |
| Hibernate & JPA (Read) | [`hibernateAndJpa`](hibernateAndJpa/) | Spring Boot `3.1.0` / Java `17` (Maven) | Layered `entities` -> `dataaccess` -> `business` -> `restapi` using `EntityManager` + Hibernate `Session` (`GET /api/cities`) |
| Hibernate & JPA (CRUD) | [`hibernateAndJpa2`](hibernateAndJpa2/) | Spring Boot `3.1.0` / Java `17` (Maven) | Full CRUD `CityController` (`GET /api/cities`, `GET /api/cities/{id}`, `POST /api/add`, `POST /api/update`, `POST /api/delete`) |
| Maven Archetype Stub | [`gky`](gky/) | Maven / Hibernate Core `6.2.3.Final` | Minimal Maven quickstart (`com.tai.gky.App`) with `hibernate-core` dependency |

## REST API Endpoints

### `springBootDemo` (`ProductsController`)
| Method | Path | Handler | Description |
| :--- | :--- | :--- | :--- |
| `GET` | `/` | `ProductsController.get()` | Returns sample product string |
| `GET` | `/products` | `ProductsController.get2()` | Returns sample product string |

### `hibernateAndJpa` & `hibernateAndJpa2` (`CityController`, base path `/api`)
| Method | Path | Module(s) | Description |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/cities` | `hibernateAndJpa`, `hibernateAndJpa2` | Lists all `City` records from MySQL |
| `GET` | `/api/cities/{id}` | `hibernateAndJpa2` | Fetches a single `City` by primary key |
| `POST` | `/api/add` | `hibernateAndJpa2` | Inserts a new `City` (`@RequestBody`) |
| `POST` | `/api/update` | `hibernateAndJpa2` | Updates an existing `City` (`@RequestBody`) |
| `POST` | `/api/delete` | `hibernateAndJpa2` | Deletes a `City` (`@RequestBody`) |

## Prerequisites & How to Run

### Maven / Spring Boot Modules (`Java 17+`)
1. Ensure a local MySQL instance is running with the `world` database (`jdbc:mysql://localhost:3306/world`) for `hibernateAndJpa` and `hibernateAndJpa2`.
2. Provide your database password via environment variable or update `application.properties`:
   ```bash
   export DB_PASSWORD=your_mysql_password
   ```
3. Build and run any Spring Boot module from its module directory:
   ```bash
   cd hibernateAndJpa2
   ./mvnw spring-boot:run
   ```
   Or compile a module without running database-dependent tests:
   ```bash
   mvn -B -f hibernateAndJpa2/pom.xml compile -DskipTests
   ```

### Legacy Non-Maven Eclipse Modules
Third-party JARs were removed from `springIntro/libs/`, `springDemoIoCAnnotation/libs/`, and `hibernateDemo/libs/` to keep the repository lightweight. To run them in Eclipse, supply the following dependencies on the classpath:
- `springIntro` & `springDemoIoCAnnotation`: Spring Framework `5.1.5.RELEASE` (`spring-core`, `spring-context`, `spring-beans`, `spring-aop`, `spring-expression`, `spring-jcl`)
- `hibernateDemo`: Hibernate `5.4.1.Final` (`hibernate-core` + transitive dependencies) and `mysql-connector-j 8.0.33`

## Known Notes & Limitations

- **Database Requirement:** `hibernateAndJpa` and `hibernateAndJpa2` require a live MySQL `world` database at runtime and for `@SpringBootTest` context loading; CI runs `mvn compile -DskipTests`.
- **Incomplete / Stub Modules:** [`hibernateDemo`](hibernateDemo/) contains only [`hibernate.cfg.xml`](hibernateDemo/src/hibernate.cfg.xml) without Java source files, and [`gky`](gky/) is a Maven quickstart stub.

## License

No `LICENSE` file is currently present in this repository. All rights remain with the author unless an open-source license (such as MIT) is added.
