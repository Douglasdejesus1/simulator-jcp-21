# simulator-jcp-21

Sistema de Simulados para Provas e Testes - Quarkus Application

Este projeto é um sistema de simulados onde você pode criar testes com a quantidade de questões que desejar, escolhendo categorias e níveis de dificuldade.

## 🚀 Funcionalidades

- ✅ Criar simulados com quantidade personalizada de questões
- ✅ Filtrar questões por categoria (Java, Algoritmos, Banco de Dados)
- ✅ Filtrar questões por dificuldade (Fácil, Médio, Difícil)
- ✅ Responder questões e receber feedback imediato
- ✅ Visualizar pontuação e porcentagem de acertos
- ✅ Adicionar novas questões ao banco de dados
- ✅ API REST completa para integração

## 📋 Banco de Questões

O sistema vem com 20 questões pré-cadastradas sobre:
- **Java**: Conceitos de POO, JVM, Collections, Streams
- **Algoritmos**: Estruturas de dados, complexidade, ordenação
- **Banco de Dados**: SQL, normalização, transações

## 🏃 Como Executar

### ⚠️ IMPORTANTE - PowerShell

No PowerShell do Windows, use `.\` antes dos comandos:
- ✅ Correto: `.\run-dev.bat`
- ❌ Errado: `run-dev.bat`

### Modo 1: Interface Web (Recomendado)

Execute a aplicação em modo dev (com live reload):

```powershell
# Windows PowerShell:
.\run-dev.bat

# Ou manualmente:
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot"
.\mvnw.cmd quarkus:dev
```

A aplicação estará disponível em: http://localhost:8080

Interface de desenvolvimento: http://localhost:8080/q/dev/

### Modo 2: Console App (Mais Rápido para Testar)

```powershell
# Windows PowerShell:
.\run-console.bat

# Ou manualmente:
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot"
.\mvnw.cmd compile
java -cp target\classes org.douglas.SimuladorConsoleApp
```

## 📖 Como Usar a API

### 1. Criar um Simulado

**POST** `http://localhost:8080/api/simulator/create`

Body:
```json
{
  "numberOfQuestions": 5,
  "category": "Java",
  "difficulty": "Médio"
}
```

Parâmetros opcionais:
- `category`: "Java", "Algoritmos", "Banco de Dados" ou deixe em branco para todas
- `difficulty`: "Fácil", "Médio", "Difícil" ou deixe em branco para todas

Resposta:
```json
{
  "simulatorId": "uuid-gerado",
  "numberOfQuestions": 5,
  "questions": [
    {
      "id": 1,
      "text": "Qual é a palavra-chave usada para herança em Java?",
      "options": ["implements", "extends", "inherits", "inherit"],
      "category": "Java",
      "difficulty": "Fácil"
    }
  ]
}
```

### 2. Responder o Simulado

**POST** `http://localhost:8080/api/simulator/submit`

Body:
```json
{
  "simulatorId": "uuid-do-simulado",
  "answers": {
    "1": 1,
    "2": 0,
    "3": 2
  }
}
```

Formato: `"questionId": answerIndex` (índice começa em 0)

Resposta:
```json
{
  "simulatorId": "uuid-do-simulado",
  "totalQuestions": 5,
  "correctAnswers": 3,
  "wrongAnswers": 2,
  "scorePercentage": 60.0,
  "questionResults": {
    "1": true,
    "2": false,
    "3": true
  }
}
```

### 3. Listar Categorias Disponíveis

**GET** `http://localhost:8080/api/simulator/categories`

### 4. Listar Níveis de Dificuldade

**GET** `http://localhost:8080/api/simulator/difficulties`

### 5. Ver Todas as Questões

**GET** `http://localhost:8080/api/simulator/questions/all`

### 6. Adicionar Nova Questão

**POST** `http://localhost:8080/api/simulator/questions/add`

Body:
```json
{
  "text": "O que é encapsulamento?",
  "options": [
    "Ocultar detalhes de implementação",
    "Criar múltiplas classes",
    "Usar herança",
    "Implementar interfaces"
  ],
  "correctAnswerIndex": 0,
  "category": "Java",
  "difficulty": "Médio"
}
```

### 7. Deletar Simulado

**DELETE** `http://localhost:8080/api/simulator/{simulatorId}`

## 🧪 Exemplos de Uso com cURL

### Criar um simulado com 3 questões fáceis de Java:
```powershell
curl -X POST http://localhost:8080/api/simulator/create -H "Content-Type: application/json" -d '{\"numberOfQuestions\":3,\"category\":\"Java\",\"difficulty\":\"Fácil\"}'
```

### Criar um simulado com 10 questões de qualquer categoria:
```powershell
curl -X POST http://localhost:8080/api/simulator/create -H "Content-Type: application/json" -d '{\"numberOfQuestions\":10}'
```

### Submeter respostas:
```powershell
curl -X POST http://localhost:8080/api/simulator/submit -H "Content-Type: application/json" -d '{\"simulatorId\":\"seu-uuid-aqui\",\"answers\":{\"1\":1,\"2\":0,\"3\":2}}'
```

## 🔧 Testando com Postman ou Insomnia

1. Importe a URL base: `http://localhost:8080/api/simulator`
2. Crie uma requisição POST para `/create`
3. Configure o body como JSON
4. Use os exemplos acima

## 📦 Pacotes e Estrutura

```
org.douglas/
├── model/              # Modelos de dados
│   ├── Question
│   ├── QuestionResponse
│   ├── SimulatorRequest
│   ├── SimulatorResponse
│   ├── AnswerRequest
│   └── ResultResponse
├── service/            # Lógica de negócio
│   ├── QuestionService
│   └── SimulatorService
└── resource/           # Endpoints REST
    └── SimulatorResource
```

## 🎯 Próximas Melhorias

- [ ] Interface web (HTML/JavaScript)
- [ ] Persistência em banco de dados
- [ ] Sistema de usuários e histórico
- [ ] Temporizador para simulados
- [ ] Importar questões de arquivo JSON/CSV
- [ ] Relatórios detalhados de desempenho

---

This project uses Quarkus, the Supersonic Subatomic Java Framework.

If you want to learn more about Quarkus, please visit its website: <https://quarkus.io/>.

## Packaging and running the application

The application can be packaged using:

```shell script
./mvnw package
```

It produces the `quarkus-run.jar` file in the `target/quarkus-app/` directory.
Be aware that it's not an _über-jar_ as the dependencies are copied into the `target/quarkus-app/lib/` directory.

The application is now runnable using `java -jar target/quarkus-app/quarkus-run.jar`.

If you want to build an _über-jar_, execute the following command:

```shell script
./mvnw package -Dquarkus.package.jar.type=uber-jar
```

The application, packaged as an _über-jar_, is now runnable using `java -jar target/*-runner.jar`.

## Creating a native executable

You can create a native executable using:

```shell script
./mvnw package -Dnative
```

Or, if you don't have GraalVM installed, you can run the native executable build in a container using:

```shell script
./mvnw package -Dnative -Dquarkus.native.container-build=true
```

You can then execute your native executable with: `./target/simulator-jcp-21-1.0.0-SNAPSHOT-runner`

If you want to learn more about building native executables, please consult <https://quarkus.io/guides/maven-tooling>.
