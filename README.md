# Shadowfox Calculator

## Overview

This project is a Java-based calculator application developed as part of learning core programming and GUI development. It includes both a console version and a graphical user interface (GUI) version built using Swing.

The application is designed to handle everyday calculations along with a few extended features like scientific operations, temperature conversion, and basic currency conversion.

---

## Features

* Basic arithmetic operations (Addition, Subtraction, Multiplication, Division)
* Scientific calculations (Square Root and Power)
* Temperature conversion:

  * Celsius to Fahrenheit
  * Fahrenheit to Celsius
* Currency conversion:

  * INR to USD
  * USD to INR
  * INR to EUR
  * EUR to INR
* GUI-based calculator with interactive buttons
* High precision calculations using BigDecimal
* Error handling for invalid inputs and division by zero

---

## Technologies Used

* Java (JDK 8 or above)
* Swing (for GUI)
* BigDecimal (for precision arithmetic)

---|

## Project Structure

```
shadowfox-calculator/
│
├── pom.xml
├── README.md
├── LEARNINGS.md
│
└── src/
    └── main/
        └── java/
            └── com/
                └── shadowfox/
                    └── calculator/
                        ├── SwingCalculator.java
                        └── ConsoleCalculator.java
```

---

## How to Run

### Compile the Project

Open terminal in the project folder and run:

```
javac -d . src/main/java/com/shadowfox/calculator/*.java
```

### Run GUI Version

```
java com.shadowfox.calculator.SwingCalculator
```

### Run Console Version

```
java com.shadowfox.calculator.ConsoleCalculator
```

---

## Notes

* Currency conversion uses fixed values (not real-time rates)
* The GUI version is built using basic Swing components and layout managers
* No external libraries are required

---

## Future Improvements

* Integrate real-time currency exchange API
* Improve user interface design using JavaFX
* Add more scientific functions (logarithms, trigonometry)
* Store calculation history
* Export results to file

---

## Author

Developed as part of the Shadowfox learning project.
