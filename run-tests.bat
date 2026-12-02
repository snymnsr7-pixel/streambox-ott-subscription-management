@echo off
cd /d "%~dp0"
if /i "%1"=="run" (
  if not exist target\classes mkdir target\classes
  dir /s /b src\main\java\*.java > target\sources.txt
  javac -encoding UTF-8 -d target\classes @target\sources.txt
  if errorlevel 1 exit /b 1
  java -cp target\classes com.streambox.app.Tester
) else (
  call mvn test
)
