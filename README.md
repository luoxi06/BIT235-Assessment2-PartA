# BIT235 Assessment 2 — Part A: Wiki Administrator Login

**Student:** Huang Chenhang
**Student ID:** s1580550
**Subject:** BIT235 Object Oriented Programming (2026, Semester 5)

A Spring Boot MVC web application that implements the first stage of the BIT235 Wiki: a login screen
that authenticates the Wiki administrator against a hard-coded account (no database, as the brief
requires), a welcome page after a successful login, and an error page for every failure.

---

## Contents of this repository

| Path | Description |
|---|---|
| `docs/BIT235-Assessment2-PartA-Report.docx` | Project report (Word) |
| `docs/BIT235-Assessment2-PartA-Report.pdf` | Project report (PDF) |
| `code/BIT235-Assessment2-PartA-WikiAdminLogin.zip` | The complete Maven project, ready to import and run |
| `.gitignore` | Excludes build output and IDE files |

The source code is also extracted below in [`src/`](src) and [`pom.xml`](pom.xml) so the project can be
read directly on GitHub without downloading the archive.

---

## Login credentials

| Field | Value |
|---|---|
| Username | `huangchenhang` (first name in lower case) |
| Password | `123` |

Every other combination is rejected. The username is trimmed and compared case-insensitively; the
password must match exactly. Both values are defined once, in
`InMemoryAdminRepository.ACCEPTABLE_USERNAME` / `ACCEPTABLE_PASSWORD`.

---

## How to run

```bash
# from the project folder (the one containing pom.xml)
mvn spring-boot:run
```

or build a runnable JAR:

```bash
mvn clean package
java -jar target/wiki-admin-login-1.0.0.jar
```

Then open <http://localhost:8080> and log in with `huangchenhang` / `123`.

IntelliJ IDEA: `File ▸ Open` → select `pom.xml` → run `WikiAdminLoginApplication`.
Eclipse: `File ▸ Import ▸ Maven ▸ Existing Maven Projects` → run `WikiAdminLoginApplication`.

Requirements: JDK 17 or newer, Maven 3.6+ (Maven is bundled with both IDEs).

---

## Pages

| Page | URL | Template |
|---|---|---|
| Login screen | `/` and `/login` | `templates/login.html` |
| Welcome page (after login) | `/welcome` | `templates/welcome.html` |
| Error page | any invalid URL | `templates/error.html` |

---

## Architecture

```
controller  →  service  →  repository  →  model
     ↓
   view (Thymeleaf)
```

* **controller** — `LoginController` (`GET`/`POST /login`), `WelcomeController` (`GET /welcome`, `POST /logout`)
* **service** — `AdminService` / `AdminServiceImpl`: validation, normalisation, authentication
* **repository** — `AdminRepository` / `InMemoryAdminRepository`: the hard-coded account
* **model** — `Admin`, `LoginForm`
* **exception** — `InvalidCredentialsException`
* **view** — `login.html`, `welcome.html`, `error.html` + `static/css/wiki-login.css`

The service depends on the repository *interface*, so Part B can replace the in-memory store with a
real data store without changing the controller or the views.

---

## Verification

The authentication rules are covered by `AdminServiceImplTest` (JUnit 5). Run them with:

```bash
mvn test
```

The report in `docs/` also records the twelve HTTP checks that were performed against the running
application (correct login, wrong password, unknown user, blank fields, case-insensitive username,
trimmed username, protected welcome page, logout, 404 page).

---

## Submission

* Moodle: “Assessment 2 — Part #1” assignment box (project zip).
* GitHub repository: `https://github.com/your-username/BIT235-Assessment2-PartA`
  (replace with the final repository URL before submitting).
