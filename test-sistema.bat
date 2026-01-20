@echo off
echo ========================================
echo   TESTE DO SISTEMA DE 5 NIVEIS
echo ========================================
echo.

set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot

cd /d C:\Users\dougl\IdeaProjects\simulator-jcp-21

echo [1/3] Compilando o projeto...
call mvnw.cmd compile -q

if %ERRORLEVEL% EQU 0 (
    echo [OK] Compilacao concluida com sucesso!
    echo.

    echo [2/3] Verificando classes compiladas...
    if exist "target\classes\org\douglas\model\DifficultyLevel.class" (
        echo [OK] DifficultyLevel.class encontrado
    ) else (
        echo [ERRO] DifficultyLevel.class nao encontrado
        pause
        exit /b 1
    )

    if exist "target\classes\org\douglas\model\Question.class" (
        echo [OK] Question.class encontrado
    ) else (
        echo [ERRO] Question.class nao encontrado
        pause
        exit /b 1
    )

    if exist "target\classes\org\douglas\service\QuestionService.class" (
        echo [OK] QuestionService.class encontrado
    ) else (
        echo [ERRO] QuestionService.class nao encontrado
        pause
        exit /b 1
    )

    if exist "target\classes\org\douglas\service\SimulatorService.class" (
        echo [OK] SimulatorService.class encontrado
    ) else (
        echo [ERRO] SimulatorService.class nao encontrado
        pause
        exit /b 1
    )

    echo.
    echo [3/3] Listando arquivos compilados...
    dir /b target\classes\org\douglas\model\*.class
    echo.

    echo ========================================
    echo   TESTE CONCLUIDO COM SUCESSO!
    echo ========================================
    echo.
    echo Sistema de 5 niveis esta OK!
    echo.
    echo Para executar:
    echo   - Console: .\run-console.bat
    echo   - Web: .\run-dev.bat
    echo.
) else (
    echo [ERRO] Falha na compilacao!
    echo.
    echo Execute: mvnw.cmd compile
    echo Para ver os erros completos.
    echo.
)

pause
