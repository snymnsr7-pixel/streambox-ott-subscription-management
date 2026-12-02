@echo off
cd /d "%~dp0"
if exist report rmdir /s /q report
mkdir report\html
javadoc -quiet -d report\html -overview overview.html -sourcepath src\main\java -tag concept:a:"Concept:" -tag contributor:a:"Written by:" -encoding UTF-8 -charset UTF-8 -subpackages com.streambox
if errorlevel 1 exit /b 1
set "CHROME=%ProgramFiles%\Google\Chrome\Application\chrome.exe"
if not exist "%CHROME%" set "CHROME=%ProgramFiles(x86)%\Google\Chrome\Application\chrome.exe"
if not exist "%CHROME%" set "CHROME=%ProgramFiles(x86)%\Microsoft\Edge\Application\msedge.exe"
if not exist "%CHROME%" set "CHROME=%ProgramFiles%\Microsoft\Edge\Application\msedge.exe"
"%CHROME%" --headless --disable-gpu --print-to-pdf="%CD%\report\Project-Report.pdf" "file:///%CD:\=/%/report/html/index.html"
echo HTML: report\html\index.html
echo PDF : report\Project-Report.pdf
