@echo off
setlocal
cd /d "%~dp0"

echo ============================================
echo ADF-11F Raven - Minecraft Forge 1.7.10 build
echo Requires: JDK 8 and Gradle 6.9.1
echo ============================================

if "%JAVA_HOME%"=="" (
  echo ERROR: JAVA_HOME is not set. Point it to a JDK 8 folder.
  exit /b 1
)

if not exist "%JAVA_HOME%\bin\javac.exe" (
  echo ERROR: JAVA_HOME does not point to a JDK installation.
  exit /b 1
)

for /f "tokens=3" %%v in ('"%JAVA_HOME%\bin\java.exe" -version 2^>^&1 ^| findstr /i "version"') do set JAVAVER=%%v
echo Detected Java: %JAVAVER%
echo NOTE: Confirm this is Java 8 (1.8.x). This script does not auto-install Java or Gradle.

where gradle >nul 2>nul
if errorlevel 1 (
  echo ERROR: Gradle is not on PATH. Install/use Gradle 6.9.1.
  exit /b 1
)

gradle --version
if errorlevel 1 exit /b 1

echo.
echo Running setupDecompWorkspace...
gradle setupDecompWorkspace
if errorlevel 1 (
  echo ERROR: Workspace setup failed. Save the full error log for diagnosis.
  exit /b 1
)

echo.
echo Running build...
gradle build
if errorlevel 1 (
  echo ERROR: Compilation failed. Save the full error log for diagnosis.
  exit /b 1
)

echo.
echo Build complete. Check build\libs\ for ADF11F_Raven-1.0.0.jar
endlocal
