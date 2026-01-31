# Simple Java Calculator (Dark Theme)

A tiny Swing-based calculator with a dark theme. Window is resizable/scalable and supports keyboard input.

## Run (Windows)

1. Install Java (JDK) 8 or newer and make sure `javac` and `java` are on PATH.
2. From the repository root run:

```powershell
javac -d out src\Calculator.java
java -cp out Calculator
```

Or just run the helper script `run.bat` (Windows PowerShell or cmd):

```powershell
./run.bat
```

## Features

- Dark theme colors
- Resizable window
- Basic arithmetic: + - * /
- Clear `C`, delete (Backspace), decimal point
- Keyboard support (numbers, + - * /, Enter for =, Esc to clear)

---

If you'd like, I can add a Maven/Gradle project, support more operations, or improve the UI theme using an external look-and-feel library (e.g., FlatLaf).