# Movie Production House

A Java desktop demo of film-studio workflows, built with object-oriented Java, JavaFX, and FXML. The FXML screens can be edited with Scene Builder.

## Features

The sign-in screen provides eight demo roles. Each role dashboard contains eight feature areas:

| Role | Feature areas |
| --- | --- |
| Actor | View scripts, rehearsal schedule, shooting status, full calendar, director feedback, costume and makeup, promotion tasks, career progress |
| Finance | Create budget, track expenses, process payments, manage investors, generate reports, review budget overruns, approve purchases, view daily cash flow |
| Director | Production dashboard, ongoing production, production alerts, daily footage, requests, crew assignments, equipment and set logs, task board |
| Producer | Daily call sheet, log incidents, request emergency resources, set location, inventory status, component completion, secure messaging, directives |
| Executive | Review pitches, approve budgets, monitor production, analyze market trends, approve talent deals, manage milestones, review test screenings, evaluate ROI |
| Exhibitor | Browse films, request film licenses, download DCP, schedule screenings, track box office, manage KDM, end engagement, generate settlement |
| Audience | Browse and search movies, watch a movie, playback history, submit a review, premium subscription, wallet, file a complaint, register an audience account |
| Compliance Officer | Compliance dashboard, approve content, review complaints, flag content, manage guidelines, assign ratings, generate reports, suspend content |

Some screens are prototypes or simulate operations; this is not a complete studio-management or payment system.

## Technology

- Java 21
- JavaFX 21 and FXML
- Maven Wrapper
- JUnit 5

## Run locally

Install JDK 21. The commands below use Windows PowerShell. From the project root, run:

```powershell
.\mvnw.cmd javafx:run
```

The login screen lists the demo email/password pairs. These are public, disposable demo credentials; never reuse them for real accounts.

## Run tests

```powershell
.\mvnw.cmd test
```

The tests cover demo-account authentication, password hashing, subscriber storage, and loading the role-feature FXML screens.

## Project layout

| Path | Contents |
| --- | --- |
| `src/main/java/` | Java application, role dashboards, models, and controllers |
| `src/main/resources/` | FXML views |
| `src/test/java/` | JUnit tests |
| `data/guidelines.txt` | Sample compliance guidelines |

## Demo data and security

All included sample names, addresses, dates, identifiers, complaints, and movie titles are fictional. Subscriber sample addresses use the reserved `example.test` domain; demo login accounts use `moviehouse.test`. Do not enter real personal, payment, or account information.

Audience registration is stored locally under `data/`. Subscriber passwords are hashed with PBKDF2-HMAC-SHA256 before storage, and legacy records are upgraded when the account next signs in. Runtime data, IDE files, and Maven build output are excluded from Git; only `data/guidelines.txt` is tracked.

The application does not connect to external services or provide a network service. Demo-role credentials are hard-coded and visible in the application, so this project is not a production authentication system. Never reuse real passwords or expose real personal or payment data in the demo.
