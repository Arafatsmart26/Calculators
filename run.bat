@echo off
REM compile
javac -d out src\Calculator.java
IF %ERRORLEVEL% NEQ 0 (
    echo Compilation failed.
    pause
    exit /b %ERRORLEVEL%
)
REM run
java -cp out Calculator
pause