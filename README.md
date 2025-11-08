# Java To-Do App

A simple **desktop To-Do application** built using **Java Swing** for the UI and **MySQL** as the database.  
The app supports **CRUD operations**: Add, Update, Delete, and View tasks.

---

## Features

- Add new tasks with title, description, due date, and status.
- Update existing tasks.
- Delete tasks from the database.
- Refresh the task list.
- Simple and clean **Swing UI**.
- Local **MySQL database** integration.

---

## Requirements

- Java 8 or higher
- MySQL Server
- IDE (IntelliJ IDEA recommended)
- Git (for version control)

---

## Setup Instructions

1. **Clone the repository**

```bash
git clone https://github.com/username/JavaTodoApp.git
cd JavaTodoApp
```

2. **Add MySQL JDBC Driver**

This project requires the **MySQL JDBC driver (Connector/J)** to connect to the database.  

1. Download it from [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/).  
2. Add the JAR to your IDE project:  

**IntelliJ IDEA:**  
`File -> Project Structure -> Libraries -> + -> Java -> select the downloaded JAR`  

---

3. **Create the database**

Open MySQL Workbench or your preferred SQL client.  
Run the provided `schema.sql` file to create the database and `tasks` table:

```sql
CREATE DATABASE IF NOT EXISTS todo_app;
USE todo_app;

CREATE TABLE IF NOT EXISTS tasks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    due_date DATE NOT NULL,
    status VARCHAR(50) NOT NULL
);
```

---

4. **Update database credentials (if needed)**

In `DBConnection.java`, update `USER` and `PASSWORD` if your MySQL credentials differ:

```java
private static final String USER = "root";
private static final String PASSWORD = "1234";
```

---

5. **Run the application**

Open `Main.java` in your IDE and run it.  
The Swing UI will open, allowing you to manage tasks.

---

## Project Structure

```
JavaTodoApp/
├─ src/
│  ├─ Main.java
│  ├─ Task.java
│  ├─ TaskDAO.java
│  └─ TaskView.java
├─ schema.sql          # SQL script to create database and table
├─ .gitignore
└─ README.md
```

---

## Future Enhancements

- Add a **TaskController** for MVC separation.
- Enable **search and filtering** by title or status.
- Implement **sorting and color-coding** for tasks.
- Package as an **executable JAR** for easier distribution.

---

## License

This project is open-source and free to use.