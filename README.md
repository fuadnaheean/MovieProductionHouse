# Movie Production House

Movie Production House is a Java desktop application that demonstrates how a film studio can coordinate production, finance, distribution, audience services, and content compliance. It uses object-oriented Java with JavaFX and FXML (designed for use with Scene Builder).

## Role portals

The sign-in screen provides eight demo roles. Each role dashboard groups its work into eight feature areas:

| Role | Example responsibilities |
| --- | --- |
| Actor | Scripts, rehearsals, shoot schedules, calendar, feedback, costume and makeup, promotion, and career progress |
| Finance | Budgets, expenses, payments, investor records, reports, overruns, purchase approvals, and cash flow |
| Director | Production status, dailies, crew requests, alerts, equipment, set logs, and task tracking |
| Producer | Call sheets, incidents, emergency requests, locations, inventory, completion tracking, messaging, and directives |
| Executive | Pitch and budget review, production monitoring, market trends, talent deals, milestones, screenings, and ROI |
| Exhibitor | Film catalog, license requests, screenings, box office, KDM, engagement closeout, and settlements |
| Audience | Movie discovery, playback, history, reviews, subscriptions, wallet, and complaints |
| Compliance Officer | Content review, approvals, complaints, flags, ratings, guidelines, reports, and suspensions |

The project contains JavaFX FXML screens and controllers for these workflows, with fictional local sample data only. Every sample name, address, date, identifier, complaint, and movie title is fabricated; subscriber addresses use the reserved `example.test` domain, and movie titles are clearly labeled as demos. Some screens are prototypes or use simulated operations; this is not a complete studio-management or payment system.

## Requirements

- JDK 21
- Windows for the commands below

## Run

From the project root:

```powershell
.\mvnw.cmd javafx:run
```

The sign-in screen lists the demo email/password pairs. They are public, disposable demo credentials; never reuse them for real accounts.

## Test

```powershell
.\mvnw.cmd test
```

Tests cover demo-account authentication, password hashing and subscriber storage, plus loading the role feature FXML screens.

## Data and security

Audience registration data is stored locally under `data/`. Registered audience passwords are hashed with PBKDF2-HMAC-SHA256 before storage; legacy audience records are upgraded to password hashes when the account next signs in. The application does not connect to external services. Runtime files, IntelliJ workspace files, and Maven build output are excluded from Git. Only `data/guidelines.txt` is tracked from the data directory.

This is a local demo, not a production authentication service. Demo-role credentials are hard-coded and visible in the application. Do not store real personal or payment data, reuse real passwords, or expose the application as a network service.
