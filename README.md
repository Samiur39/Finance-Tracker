# FinTrack — Student Finance Tracker

## Description

**FinTrack** is a desktop-based **Student Finance Tracker** developed in **Java** using **Java Swing**. The application helps students manage their personal finances by tracking budgets, recording expenses, monitoring spending by category, setting savings goals, and managing application preferences.

The application uses a clean, modern dark-themed graphical user interface with separate screens for **Home, Spending Breakdown, Savings Goals, and Settings**. The main navigation connects these screens through a reusable `BaseFrame` class. 

## Technologies Used

* **Java**
* **Java Swing** — Graphical User Interface
* **AWT** — GUI components, events, graphics, and styling
* **Java Collections**

  * `ArrayList`
  * `HashMap`
  * `Map`
* **File Handling**

  * `FileWriter`
  * `FileReader`
  * `PrintWriter`
  * `BufferedReader`
* **Java Date & Time API**

  * `LocalDate`
  * `LocalDateTime`
  * `DateTimeFormatter`
* **Object-Oriented Programming**

  * Classes
  * Inheritance
  * Encapsulation
  * Singleton design pattern

## Features

### 1. Login System

The application starts with a login screen containing username and password fields. It also provides a **Continue as Guest** option. 

### Demo Login

```text
Username: Samiur
Password: 1234
```

The login implementation validates these demo credentials before opening the main application. 

---

## 2. Home — Budget & Expense Tracking

The Home screen is the main dashboard of the application.

It provides:

* Current total budget
* Total amount spent
* Remaining budget
* Budget usage progress bar
* Recent expenses
* Add Expense functionality
* Automatic calculation of remaining budget

The application calculates the remaining amount as:

```text
Remaining = Total Budget - Total Spent
```

The budget progress indicator also changes according to spending percentage. 

### Adding an Expense

Users can add an expense by selecting a category, entering an amount, date, and optional description.

Available categories include:

```text
Food
Transport
Study
Rent
Health
Fun
Shopping
Other
```



Each expense is stored with:

* Category
* Amount
* Date
* Description

and the total spent amount is updated automatically. 

---

## 3. Spending Breakdown

The **Spending Breakdown** screen provides a visual representation of expenses.

It includes:

* Donut chart
* Category legend
* Percentage spent by category
* Amount spent per category
* Progress bars for individual categories

The chart is generated dynamically from the user's recorded expenses and displays the total spending in the center. 

A category breakdown is also displayed below the chart, showing the category name, percentage, and amount spent. 

---

## 4. Savings Goals

The **Saving Goals** section allows users to create and track a savings target.

Features include:

* Total amount saved
* Savings goal amount
* Percentage of goal completed
* Progress bar
* Remaining amount
* Add savings
* Edit savings goal
* Saving tips

Users can add a saving amount through a dialog, and the savings total is updated accordingly. 

The savings goal can also be modified at any time by entering a new target amount. 

### Saving Tips

The application includes simple saving suggestions such as:

* Skip daily coffee
* Cook your own meals
* Review subscriptions



---

## 5. Settings

The Settings screen provides several account, preference, and data-management options.

### Account

* Edit Profile
* Change Password

### Preferences

* Change Currency
* Set Monthly Reset Day

Supported currencies include:

```text
BDT — Bangladeshi Taka (৳)
USD — US Dollar ($)
EUR — Euro (€)
GBP — British Pound (£)
INR — Indian Rupee (₹)
```

Users can also select a monthly reset day between **1 and 28**. 

### Data Management

* Save expenses to file
* View saved expenses
* Clear all application data
* Export data as CSV
* Export data as JSON

The application can generate timestamped CSV or JSON export files containing expense information. 

---

## 6. Expense File Storage

Expenses can be saved to:

```text
expenses.txt
```

The file stores information such as:

* Date
* Category
* Amount
* Description
* Total spent

The application appends saved expense records to the file rather than replacing previous saved records. 

Example structure:

```text
=== Saved on 28 Apr 2026 13:18 | User: Samiur ===
DATE                      CATEGORY                       AMOUNT
----------------------------------------------------------------
28 Apr 2026               Shopping                       £11111111
TOTAL SPENT:                                             £11111151
```

The project includes an `expenses.txt` file containing previously saved expense records. 

---

## Project Structure

```text
FinTrack/
│
├── Main.java
├── LoginFrame.java
├── BaseFrame.java
├── AppUser.java
├── HomeFrame.java
├── PieChartFrame.java
├── GoalFrame.java
├── SettingsFrame.java
│
└── expenses.txt
```

### File Description

| File                 | Purpose                                         |
| -------------------- | ----------------------------------------------- |
| `Main.java`          | Entry point of the application                  |
| `LoginFrame.java`    | Handles login and guest access                  |
| `BaseFrame.java`     | Provides common UI components and navigation    |
| `AppUser.java`       | Stores and manages user financial data          |
| `HomeFrame.java`     | Budget and expense dashboard                    |
| `PieChartFrame.java` | Displays spending breakdown                     |
| `GoalFrame.java`     | Handles savings goals                           |
| `SettingsFrame.java` | Account, preferences, data saving and exporting |
| `expenses.txt`       | Stores saved expense records                    |

The `Main` class launches the application by creating the `LoginFrame`. 

---

## Application Navigation

The application uses a bottom navigation bar with four main sections:

```text
┌──────────────────────────────────────┐
│                                      │
│              FinTrack                │
│                                      │
│        Application Content           │
│                                      │
├──────────────────────────────────────┤
│  Home │ Charts │ Goals │ Settings   │
└──────────────────────────────────────┘
```

The navigation system allows users to switch between:

1. **Home**
2. **Charts**
3. **Goals**
4. **Settings**

This navigation is implemented centrally in `BaseFrame`, which creates and manages the four screens. 

---

## Application Flow

```text
                    ┌──────────────┐
                    │   Main.java  │
                    └──────┬───────┘
                           │
                           ▼
                    ┌──────────────┐
                    │ Login Screen │
                    └──────┬───────┘
                           │
                 ┌─────────┴─────────┐
                 │                   │
                 ▼                   ▼
             Sign In              Guest
                 │                   │
                 └─────────┬─────────┘
                           ▼
                    ┌──────────────┐
                    │     Home     │
                    └──────┬───────┘
                           │
        ┌──────────────────┼──────────────────┐
        ▼                  ▼                  ▼
     Charts              Goals             Settings
        │                  │                  │
        │                  │                  ├── Profile
        │                  │                  ├── Currency
        │                  │                  ├── Reset Day
        │                  │                  ├── Save Expenses
        │                  │                  ├── View Expenses
        │                  │                  ├── Export Data
        │                  │                  └── Clear Data
        │                  │
        │                  ├── Set Goal
        │                  └── Add Saving
        │
        └── Spending Breakdown
```

## Data Management

The application's central `AppUser` class stores:

* Username
* Total budget
* Total spent
* Total saved
* Savings goal
* Currency
* Monthly reset day
* Expense records

It also calculates remaining budget and aggregates expenses by category.  

The application uses a **Singleton** approach for `AppUser`, ensuring that the different screens access the same user data during a session. 

## How to Run

### 1. Install Java

Make sure **JDK** is installed on your computer.

Check your Java installation:

```bash
java -version
```

Check the Java compiler:

```bash
javac -version
```

### 2. Place All Files in One Folder

Make sure the Java source files are located in the same directory:

```text
FinTrack/
├── Main.java
├── LoginFrame.java
├── BaseFrame.java
├── AppUser.java
├── HomeFrame.java
├── PieChartFrame.java
├── GoalFrame.java
└── SettingsFrame.java
```

### 3. Compile the Project

Open a terminal inside the project directory and run:

```bash
javac *.java
```

### 4. Run the Application

```bash
java Main
```

The login screen will appear when the application starts.

## Demo Credentials

```text
Username: Samiur
Password: 1234
```

You can also use:

```text
Continue as Guest
```

to access the application without signing in. 

## Key Programming Concepts

This project demonstrates several important Java programming concepts:

* Object-Oriented Programming
* Classes and objects
* Inheritance
* Encapsulation
* Singleton design pattern
* Java Swing GUI development
* Event handling
* `ActionListener`
* `MouseListener`
* Custom graphics using `Graphics2D`
* Custom rounded panels
* Progress bars
* Dialog boxes
* ArrayList
* HashMap
* File input/output
* CSV and JSON data export
* Date and time formatting
* Dynamic data visualization

## Project Objective

The main objective of **FinTrack** is to provide students with a simple graphical tool for managing their personal finances.

Instead of maintaining expenses manually, users can:

* Set a budget
* Record daily expenses
* Monitor remaining money
* Analyze spending habits
* Set savings targets
* Track savings progress
* Change currency preferences
* Save and export financial records

The project combines **Java programming fundamentals with GUI development and practical financial-management functionality**, making it suitable as an academic Java project as well as a basic personal finance application.
