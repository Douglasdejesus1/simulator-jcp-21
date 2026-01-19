@echo off
echo ========================================
echo   EXECUTAR SIMULADOR (Console Mode)
echo ========================================
echo.

set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot

cd /d C:\Users\dougl\IdeaProjects\simulator-jcp-21

echo Compilando o projeto...
call mvnw.cmd compile

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo   Compilacao concluida com sucesso!
    echo   Iniciando o simulador...
    echo ========================================
    echo.
    java -cp target\classes org.douglas.SimuladorConsoleApp
) else (
    echo.
    echo ERRO: Falha na compilacao!
    echo.
    pause
)
