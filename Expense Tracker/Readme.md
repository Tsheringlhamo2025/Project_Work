# Expense Tracker

A simple **Java console-based Expense Tracker** designed to help users record, view, search, and manage their daily expenses while keeping track of a monthly budget.

## 📌 About the Project

The Expense Tracker was developed as a beginner-friendly Java project to practice **Object-Oriented Programming (OOP)** concepts and basic data management.

The application allows users to:

* Add expenses
* View all recorded expenses
* Search expenses by item
* Search expenses by category
* Search expenses by date
* Set a monthly budget
* View total expenses and remaining budget

The project uses a menu-driven console interface so that users can interact with the application easily.

---

## ✨ Features

### 1. Add Expense

Users can add a new expense by entering:

* Item name
* Price
* Category

Available categories:

* Food
* Transport
* Shopping
* Entertainment
* Other

The application automatically records the current date when an expense is added.

Users can also choose to add another expense without returning to the main menu.

---

### 2. View Expenses

All recorded expenses are displayed in a table format.

Example:

```text
==================== EXPENSES ====================

Date          Item             Category          Price
--------------------------------------------------------
2026-08-27    Lunch            Food              Nu. 150.00
2026-08-27    Bus              Transport         Nu. 50.00
2026-08-27    Shirt            Shopping           Nu. 1500.00
--------------------------------------------------------
```

---

### 3. Search Expenses

Users can search their expenses using three different methods:

#### Search by Item

Search for an expense using its item name.

#### Search by Category

Search expenses belonging to a specific category.

#### Search by Date

Search expenses recorded on a specific date using the format:

```text
YYYY-MM-DD
```

For example:

```text
2026-08-27
```

---

### 4. Budget Review

The Budget Review feature allows users to:

* Set a monthly budget
* View their budget
* View total expenses
* View the remaining budget

Example:

```text
========== BUDGET REVIEW ==========

Monthly Budget:   Nu. 20000.0
Total Expenses:   Nu. 5500.0
Remaining Budget: Nu. 14500.0

You are within your budget.
```

The application also warns the user when expenses exceed the monthly budget.

---

## 🛠️ Technologies Used

* **Java**
* `ArrayList`
* `Scanner`
* `LocalDate`
* Object-Oriented Programming (OOP)

---

## 📂 Project Structure

```text
Expense Tracker/
│
├── Main.java
├── Expense.java
├── ExpenseManager.java
└── README.md
```

### `Main.java`

Handles:

* Main menu
* User input
* Menu navigation
* Add Expense interaction
* Search interaction
* Budget Review interaction

### `Expense.java`

Represents a single expense.

It contains:

* Date
* Item
* Category
* Price

It also contains methods for retrieving and displaying expense information.

### `ExpenseManager.java`

Manages the collection of expenses using an `ArrayList`.

It handles:

* Adding expenses
* Viewing expenses
* Searching expenses
* Setting the monthly budget
* Calculating total expenses
* Calculating remaining budget

---

## 🧠 Concepts Practiced

This project helped me practice several fundamental Java concepts:

### Classes and Objects

The project uses separate classes to organize the program.

For example:

```java
Expense ex = new Expense(item, category, price);
```

creates an `Expense` object.

### Constructors

The `Expense` constructor initializes the information for each expense.

### Encapsulation

Expense fields are kept private and accessed through getter methods.

Example:

```java
private String item;

public String getItem() {
    return item;
}
```

### ArrayList

An `ArrayList` is used to store multiple `Expense` objects.

```java
private ArrayList<Expense> expenses = new ArrayList<>();
```

### For Loop

The `for` loop is used to go through the expenses stored in the `ArrayList`.

```java
for (Expense ex : expenses) {
    // process each expense
}
```

### If Statements

`if` conditions are used to check whether an expense matches a search condition.

For example:

```java
if (ex.getCategory().equalsIgnoreCase(searchCat)) {
    ex.displayRow();
}
```

### Switch Statements

`switch` statements are used for menu and category selections.

### LocalDate

`LocalDate` is used to automatically record the date when an expense is created.

---

## ▶️ How to Run

Make sure Java is installed on your computer.

Open a terminal inside the project folder.

### Compile

```bash
javac Main.java Expense.java ExpenseManager.java
```

### Run

```bash
java Main
```

Alternatively, if the Java compiler automatically compiles the required classes through dependencies, you can use:

```bash
javac Main.java
java Main
```

---

## 📋 Main Menu

When the program starts, users see:

```text
================================
       SAVE MONEY AND INVEST
================================

1. Add Expense
2. View Expenses
3. Search Expenses
4. Budget Review
5. Exit

Enter choice:
```

---

## 🔮 Future Improvements

Possible improvements for future versions include:

* Save expenses permanently to a file
* Load previously saved expenses when the program starts
* Edit existing expenses
* Delete expenses
* Search expenses using a date range
* Improve input validation
* Add monthly expense reports
* Add spending summaries by category
* Create a graphical user interface (GUI)
* Connect the application to a database

---

## 🎯 Learning Outcome

This project was created to strengthen my understanding of Java programming by applying programming concepts to a practical application.

Through this project, I practiced:

* Java syntax
* Classes and objects
* Constructors
* Methods
* Encapsulation
* `ArrayList`
* Loops
* Conditional statements
* `switch` statements
* User input using `Scanner`
* Date handling using `LocalDate`
* Basic project organization

The project also helped me understand how different classes can work together to build a complete application.

---

## 👩‍💻 Author

**Tshering Lhamo**

## 📄 License

This project is created for **learning purposes**.
