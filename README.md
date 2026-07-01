# 🧮 MVC Calculator — Java

A calculator application built in **Java**, implementing the **Model-View-Controller (MVC)** design pattern with **three distinct views**: Simple, Binary, and Scientific.

This project was developed as part of a Software Design course (Conception de Logiciel) to demonstrate a clean separation between business logic, presentation, and user interaction handling.

---

## 📐 Architecture

The project strictly follows the MVC pattern:

- **Model** — holds the business logic and current calculation state. Independent of any UI.
- **View** — handles all display logic and captures user input, but delegates all interaction handling to the Controller. A single Model can be observed by multiple Views.
- **Controller** — receives user actions from the View and updates the Model accordingly. Acts as the glue between View and Model.

```
     ┌────────┐        updates        ┌─────────┐
     │  View  │ ─────────────────────▶│Controller│
     └────────┘                       └─────────┘
          ▲                                 │
          │ notifies                        │ modifies
          │                                 ▼
          └───────────────────────────  ┌────────┐
                                         │ Model  │
                                         └────────┘
```

---

## ✨ Features

- **Simple View** — addition, subtraction, multiplication, division with full input validation (division by zero, invalid input, etc.)
- **Binary View** — the same four operations, performed on binary numbers
- **Scientific View** — extended operations: `sin`, `cos`, `sqrt`, and more
- One shared Model can be driven by any of the three Views/Controllers

---

## 🖥️ Screenshots

### Simple Calculator View
![Simple Calculator](screenshots/simple_calculator.png)

### Binary Calculator View
![Binary Calculator](screenshots/binary_calculator.png)

### Scientific Calculator View
![Scientific Calculator](screenshots/scientific_calculator.png)
---

## 🛠️ Tech Stack

- **Language:** Java
- **UI:** Java Swing / JavaFX
- **Pattern:** MVC (Model-View-Controller)

---

## 🚀 Getting Started

### Prerequisites
- JDK 8 or higher installed

### Run locally

```bash
git clone https://github.com/YOUR_USERNAME/mvc-calculator-java.git
cd mvc-calculator-java

# Compile (Bash/macOS/Linux)
javac -d bin src/Main.java src/model/*.java src/view/*.java src/controller/*.java

# Compile (Windows PowerShell)
javac -d bin src/Main.java src/model/*.java src/view/*.java src/controller/*.java

# Run
java -cp bin Main
```

*(Adjust the compile/run commands to match your actual entry point and folder layout.)*

---

## 📁 Project Structure

```
src/
├── model/         # Business logic (calculations, state)
├── view/          # UI components (Simple, Binary, Scientific)
├── controller/    # Bridges View actions to Model updates
└── Main.java      # Application entry point
```

---

## 📚 Context

Developed for the **Conception de Logiciel** module — 3rd year Computer Engineering, Faculté des Sciences, Université M'Hammed Bouguerra de Boumerdès.

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

---

## 👤 Author

**abdellah bengriche**
GitHub: [@abdo0412](https://github.com/abdo0412)
