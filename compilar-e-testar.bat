@echo off
echo ========================================
echo   COMPILACAO E TESTE FINAL
echo ========================================
echo.

set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot

cd /d C:\Users\dougl\IdeaProjects\simulator-jcp-21

echo [1/2] Compilando o projeto...
echo.
call mvnw.cmd clean compile

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo   COMPILACAO CONCLUIDA COM SUCESSO!
    echo ========================================
    echo.
    echo [2/2] Testando o console app...
    echo.
    java -cp target\classes org.douglas.SimuladorConsoleApp
) else (
    echo.
    echo ========================================
    echo   ERRO NA COMPILACAO!
    echo ========================================
    echo.
    echo Verifique os erros acima.
)

pause
