# WorkSphere

WorkSphere is an employee management application built with
Java 21. It is being developed incrementally into a full-stack
application for managing employees, departments, attendance,
and leave requests.

## Current Features

- Employee object creation and initialization
- Encapsulation using private fields and public methods
- Constructor overloading
- Employee age and experience validation
- Experience-level classification
- Age-category classification
- Reusable employee display functionality

## Technology Stack

| Technology | Purpose |
|------------|---------|
| Java 21 | Application development |
| IntelliJ IDEA | Development environment |
| Git | Version control |
| GitHub | Repository hosting |

## Project Structure

```text
WorkSphere/
├── src/
│   └── com/
│       └── worksphere/
│           ├── Main.java
│           └── model/
│               └── Employee.java
├── .gitignore
└── README.md
```

## Getting Started

### Prerequisites

- Java JDK 21
- Git

### Clone the repository

```bash
git clone https://github.com/Mahek1101/WorkSphere.git
cd WorkSphere
```

### Compile and run

```bash
mkdir -p out
javac -d out src/com/worksphere/model/Employee.java src/com/worksphere/Main.java
java -cp out com.worksphere.Main
```

## Development Roadmap

- [x] Core Java and object-oriented programming
- [x] Employee model and basic validation
- [ ] Employee CRUD operations
- [ ] Java Collections and Stream API
- [ ] PostgreSQL database integration
- [ ] Spring Boot REST APIs
- [ ] Spring Security and JWT authentication
- [ ] Role-based access control
- [ ] React and TypeScript frontend
- [ ] Automated testing
- [ ] Docker containerization
- [ ] CI/CD with GitHub Actions
- [ ] AWS deployment

## Author

Mahek Patel

[GitHub Profile](https://github.com/Mahek1101)