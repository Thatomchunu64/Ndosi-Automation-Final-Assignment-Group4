# Web & API Automation Assessment

## Overview

This repository contains two independent automation testing projects developed as part of the automation assessment.

The projects cover both Web UI Automation and API Automation, focusing on user registration, account approval, role management and authentication verification.

## Projects

### 1. Web Automation Project

Automates the user management and authentication workflow through the application's user interface.

**Test scenarios:**
- Register a new user with unique user details.
- Select the "Do Not Use" group option.
- Approve the newly registered user using an existing admin account.
- Assign the admin role to the newly registered user.
- Log in using the newly created account.
- Verify successful authentication.
- Verify that the logged-in user has the admin role.

[View Web Project](./WEB-FINAL-ASSESSMENT)

### 2. API Automation Project

Automates the same user management and authentication workflow through API requests.

**Test scenarios:**
- Register a new user with unique user details.
- Select the "Do Not Use" group option.
- Approve the newly registered user using an existing admin account.
- Assign the admin role to the newly registered user.
- Log in using the newly created account.
- Verify successful authentication.
- Verify that the logged-in user has the admin role.

[View API Project](./API-FINAL-ASSESSMENT)

## Technologies & Tools

Technologies and frameworks used across the projects include:

- Java
- Maven
- Selenium WebDriver (Web Automation)
- Rest-Assured (API Automation)
- TestNG
- Git & GitHub
- GitHub Actions (CI/CD)

## CI/CD

Both projects have independent GitHub Actions workflows configured to:

- Trigger automated execution on every push to the repository.
- Execute scheduled automation runs daily at midnight (South African time).

## Project Documentation & Reports

Each project contains its own README with setup instructions, execution guidelines and relevant technical documentation.

Detailed test reports and supporting evidence are maintained separately for each project.

## Repository Structure

```text
Web-API-Automation-Assessment/
│
├── API-Project/
│   ├── src/
│   ├── pom.xml
│   └── README.md
│
├── Web-Project/
│   ├── src/
│   ├── pom.xml
│   └── README.md
│
├── .github/
│   └── workflows/
│       ├── api-tests.yml
│       └── web-tests.yml
│
├── .gitignore
└── README.md
```

---

**Note:** This repository is structured to maintain separation between the Web and API automation projects while providing a single location for assessment submission.