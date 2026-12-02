@echo off
setlocal EnableExtensions

for /f "tokens=2 delims=:" %%A in ('chcp') do for %%B in (%%A) do set "PREV_CP=%%B"
chcp 65001 >nul

set "SCRIPT_DIR=%~dp0"

if "%~1"=="" (
    call "%SCRIPT_DIR%gradlew.bat" -q validate
) else (
    set "TARGET=%~1"
    if not "%TARGET:~3%"=="" if "%TARGET:~-1%"=="\" set "TARGET=%TARGET:~0,-1%"
    if "%TARGET%"=="%TARGET:~0,2%\" set "TARGET=%TARGET:~0,2%/"
    call "%SCRIPT_DIR%gradlew.bat" -q validate -Pmod="%TARGET%"
)
set "EXIT_CODE=%ERRORLEVEL%"
@REM if defined PREV_CP chcp %PREV_CP% >nul
exit /b %EXIT_CODE%
