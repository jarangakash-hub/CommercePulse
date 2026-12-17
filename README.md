# CommercePulse – E-Commerce Management System

CommercePulse is a Java and MySQL-based E-Commerce Management System developed to manage essential e-commerce operations through a console-based application.

The project demonstrates Java programming, object-oriented programming, JDBC database connectivity, SQL operations, and Maven-based testing.

## Features

- Customer management
- Product management
- Category management
- Order management
- Order item management
- Payment management
- MySQL database integration
- CRUD operations (Create, Read, Update, Delete)
- Database connection using environment variables
- Automated testing with Maven

## Tech Stack

| Technology | Purpose |
|---|---|
| Java | Application development |
| MySQL | Database management |
| JDBC | Java-MySQL connectivity |
| Maven | Project and dependency management |
| JUnit | Application testing |
| Git & GitHub | Version control |

## Project Structure

```text
CommercePulse/
├── README.md
├── .gitignore
├── commercepulse-app/
│   ├── pom.xml
│   └── src/
└── database/
    └── CommercePulse_Database.sql
```

## Database

The project uses a MySQL database named `ecommerce_db`.

The database export is available here:

`database/CommercePulse_Database.sql`

### Database Tables

- customers
- products
- categories
- orders
- order_items
- payments
- employees

### Database Setup

1. Open MySQL Workbench.
2. Create a database:

```sql
CREATE DATABASE ecommerce_db;
```

3. Select the `ecommerce_db` database.
4. Open and execute `database/CommercePulse_Database.sql` to import the tables and sample data.

## Configuration

The application reads database credentials from environment variables to avoid hardcoding sensitive information.

Set these variables before running the application.

### Windows PowerShell

```powershell
$env:DB_USER="your_mysql_username"
$env:DB_PASSWORD="your_mysql_password"
```

### Git Bash

```bash
export DB_USER="your_mysql_username"
export DB_PASSWORD="your_mysql_password"
```

Replace the example values with your own local MySQL credentials. Never commit real passwords to GitHub.

## How to Run the Project

### Prerequisites

- JDK 17 or later
- MySQL Server
- MySQL Workbench
- Apache Maven
- Git

### Step 1: Clone the Repository

```bash
git clone https://github.com/jarangakash-hub/CommercePulse.git
```

### Step 2: Open the Project

```bash
cd CommercePulse/commercepulse-app
```

### Step 3: Configure Database Credentials

Set `DB_USER` and `DB_PASSWORD` as explained in the Configuration section.

### Step 4: Run the Application

```bash
mvn exec:java -Dexec.mainClass="com.commercepulse.App"
```

### Step 5: Run Tests

```bash
mvn clean test
```

## Testing

The project has been tested using Maven.

Latest recorded test result:

- Tests run: 25
- Failures: 0
- Errors: 0

## Learning Outcomes

Through this project, I gained practical experience in:

- Java application development
- Object-oriented programming concepts
- JDBC connectivity
- MySQL database design and SQL queries
- Implementing CRUD operations
- Maven project management
- Writing and executing automated tests
- Git and GitHub version control
- Managing database credentials securely

## Author

**Akash Jarang**

GitHub: [jarangakash-hub](https://github.com/jarangakash-hub)

---

*CommercePulse – Building practical solutions with Java and MySQL.*