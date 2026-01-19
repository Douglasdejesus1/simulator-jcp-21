# 🎓 GUIA COMPLETO - Sistema de Simulados JCP-21

## 📚 O que é este projeto?

Este é um **Sistema de Simulados** completo desenvolvido em Java 21 com Quarkus, que permite criar testes personalizados com a quantidade de questões que você determinar!

## ✨ Principais Características

✅ **Flexível**: Escolha quantas questões quiser (de 1 até 20)
✅ **Personalizável**: Filtre por categoria e dificuldade
✅ **Múltiplas Interfaces**: API REST, Interface Web e Console
✅ **Banco de Questões**: 20 questões pré-cadastradas sobre Java, Algoritmos e Banco de Dados
✅ **Feedback Imediato**: Veja sua pontuação e quais questões acertou/errou
✅ **Extensível**: Adicione suas próprias questões facilmente

## 🚀 Como Executar

### Opção 1: Usando o Script (MAIS FÁCIL)

```bash
# Windows
run-dev.bat
```

### Opção 2: Manualmente

```bash
# Configure o JAVA_HOME primeiro
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot

# Execute em modo dev
.\mvnw.cmd quarkus:dev
```

### Opção 3: Console Application (Sem servidor)

Compile e execute a classe `SimuladorConsoleApp`:

```bash
.\mvnw.cmd compile
java -cp target/classes org.douglas.SimuladorConsoleApp
```

## 🌐 Acessando a Aplicação

Após iniciar com `quarkus:dev`, acesse:

- **Interface Web**: http://localhost:8080
- **Dev UI**: http://localhost:8080/q/dev
- **API REST**: http://localhost:8080/api/simulator

## 💻 Usando a Interface Web

1. Abra http://localhost:8080 no navegador
2. Configure seu simulado:
   - Número de questões
   - Categoria (Java, Algoritmos, Banco de Dados ou Todas)
   - Dificuldade (Fácil, Médio, Difícil ou Todas)
3. Clique em "Iniciar Simulado"
4. Responda as questões
5. Veja seu resultado!

## 📡 Usando a API REST

### 1. Criar um Simulado

**Endpoint**: `POST /api/simulator/create`

**Exemplo com 5 questões de Java (nível Médio)**:
```json
{
  "numberOfQuestions": 5,
  "category": "Java",
  "difficulty": "Médio"
}
```

**Exemplo com 10 questões (todas categorias e dificuldades)**:
```json
{
  "numberOfQuestions": 10
}
```

**Resposta**:
```json
{
  "simulatorId": "abc123...",
  "numberOfQuestions": 5,
  "questions": [
    {
      "id": 1,
      "text": "Qual é a palavra-chave usada para herança em Java?",
      "options": ["implements", "extends", "inherits", "inherit"],
      "category": "Java",
      "difficulty": "Fácil"
    }
    // ... mais questões
  ]
}
```

### 2. Enviar Respostas

**Endpoint**: `POST /api/simulator/submit`

**Body**:
```json
{
  "simulatorId": "abc123...",
  "answers": {
    "1": 1,
    "5": 0,
    "8": 2
  }
}
```

*Formato*: `"questionId": índice_da_opção` (índice começa em 0)

**Resposta**:
```json
{
  "simulatorId": "abc123...",
  "totalQuestions": 5,
  "correctAnswers": 3,
  "wrongAnswers": 2,
  "scorePercentage": 60.0,
  "questionResults": {
    "1": true,
    "5": false,
    "8": true
  }
}
```

### 3. Outros Endpoints

- **GET** `/api/simulator/categories` - Lista categorias disponíveis
- **GET** `/api/simulator/difficulties` - Lista níveis de dificuldade
- **GET** `/api/simulator/questions/all` - Ver todas as questões
- **POST** `/api/simulator/questions/add` - Adicionar nova questão
- **DELETE** `/api/simulator/{id}` - Deletar simulado

## 🧪 Testando com cURL

### Windows PowerShell:

**Criar simulado**:
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/simulator/create" -Method POST -ContentType "application/json" -Body '{"numberOfQuestions":3,"category":"Java"}'
```

**Ver categorias**:
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/simulator/categories" -Method GET
```

### Com curl:

**Criar simulado**:
```bash
curl -X POST http://localhost:8080/api/simulator/create \
  -H "Content-Type: application/json" \
  -d "{\"numberOfQuestions\":5,\"category\":\"Java\",\"difficulty\":\"Médio\"}"
```

**Submeter respostas**:
```bash
curl -X POST http://localhost:8080/api/simulator/submit \
  -H "Content-Type: application/json" \
  -d "{\"simulatorId\":\"seu-id-aqui\",\"answers\":{\"1\":1,\"2\":0}}"
```

## 📦 Estrutura do Projeto

```
simulator-jcp-21/
├── src/main/java/org/douglas/
│   ├── model/                    # Modelos de dados
│   │   ├── Question.java         # Modelo de questão
│   │   ├── QuestionResponse.java # Questão sem resposta correta
│   │   ├── SimulatorRequest.java # Request para criar simulado
│   │   ├── SimulatorResponse.java # Response com o simulado
│   │   ├── AnswerRequest.java    # Request com respostas
│   │   └── ResultResponse.java   # Resultado do simulado
│   │
│   ├── service/                  # Lógica de negócio
│   │   ├── QuestionService.java  # Gerencia banco de questões
│   │   └── SimulatorService.java # Gerencia simulados
│   │
│   ├── resource/                 # API REST
│   │   └── SimulatorResource.java # Endpoints REST
│   │
│   └── SimuladorConsoleApp.java  # App console standalone
│
└── src/main/resources/
    └── META-INF/resources/
        └── index.html            # Interface web

```

## 🎯 Banco de Questões

O sistema vem com **20 questões** pré-cadastradas:

### Java (10 questões)
- Herança, polimorfismo, encapsulamento
- JVM, tipos primitivos, Strings
- Interfaces, classes finais
- Streams, Garbage Collector

### Algoritmos (5 questões)
- Busca binária, complexidade
- Ordenação estável
- Estruturas de dados (LIFO, FIFO)
- Árvores binárias de busca

### Banco de Dados (5 questões)
- SQL básico
- Chaves primárias
- Normalização
- Transações ACID

## ➕ Adicionando Novas Questões

### Via API:

```json
POST /api/simulator/questions/add

{
  "text": "Qual é o princípio SOLID representado pela letra 'S'?",
  "options": [
    "Single Responsibility",
    "Substitution",
    "Segregation",
    "Support"
  ],
  "correctAnswerIndex": 0,
  "category": "Java",
  "difficulty": "Médio"
}
```

### Via Código:

Edite `QuestionService.java` e adicione no método `initializeQuestions()`:

```java
questionBank.add(new Question(21L, 
    "Sua pergunta aqui?",
    List.of("Opção 1", "Opção 2", "Opção 3", "Opção 4"),
    0, // índice da resposta correta (0-3)
    "Categoria", 
    "Dificuldade"));
```

## 🎮 Exemplo de Uso Completo

### Cenário: Quero fazer um simulado com 3 questões fáceis de Java

1. **Criar o simulado**:
```bash
curl -X POST http://localhost:8080/api/simulator/create \
  -H "Content-Type: application/json" \
  -d '{"numberOfQuestions":3,"category":"Java","difficulty":"Fácil"}'
```

2. **Resposta** (copie o simulatorId):
```json
{
  "simulatorId": "550e8400-e29b-41d4-a716-446655440000",
  "numberOfQuestions": 3,
  "questions": [...]
}
```

3. **Responder** (substitua o simulatorId):
```bash
curl -X POST http://localhost:8080/api/simulator/submit \
  -H "Content-Type: application/json" \
  -d '{
    "simulatorId": "550e8400-e29b-41d4-a716-446655440000",
    "answers": {
      "1": 1,
      "2": 1,
      "3": 1
    }
  }'
```

4. **Ver resultado**:
```json
{
  "simulatorId": "550e8400-e29b-41d4-a716-446655440000",
  "totalQuestions": 3,
  "correctAnswers": 3,
  "wrongAnswers": 0,
  "scorePercentage": 100.0,
  "questionResults": {
    "1": true,
    "2": true,
    "3": true
  }
}
```

## 🔧 Tecnologias Utilizadas

- **Java 21** - Linguagem de programação
- **Quarkus 3.30.6** - Framework supersônico
- **JAX-RS** - API REST
- **Jackson** - Serialização JSON
- **Maven** - Gerenciamento de dependências

## 📝 Dicas

1. **Ambiente de Desenvolvimento**: Use `quarkus:dev` para live reload
2. **Teste a API**: Use o Swagger UI em http://localhost:8080/q/swagger-ui (se habilitado)
3. **Debug**: Logs aparecem no console onde você executou `quarkus:dev`
4. **Postman**: Importe as requisições para facilitar testes

## 🎓 Próximos Passos

Melhorias futuras planejadas:
- [ ] Persistência em banco de dados (H2/PostgreSQL)
- [ ] Sistema de usuários e autenticação
- [ ] Histórico de simulados
- [ ] Temporizador por questão
- [ ] Importação de questões via CSV/JSON
- [ ] Relatórios gráficos
- [ ] Ranking de pontuações

## ❓ Problemas Comuns

**Erro: "JAVA_HOME not defined"**
- Solução: Use o script `run-dev.bat` ou configure JAVA_HOME manualmente

**Erro: "Port 8080 already in use"**
- Solução: Mude a porta em `application.properties`: `quarkus.http.port=8081`

**Erro ao compilar**
- Solução: Certifique-se de ter Java 21 instalado: `java -version`

## 📞 Suporte

Este é um projeto educacional. Sinta-se livre para:
- Modificar e adaptar às suas necessidades
- Adicionar novas questões
- Criar novos recursos
- Compartilhar melhorias

---

**Desenvolvido com ❤️ para ajudar nos estudos!**

Boa sorte nos seus simulados! 🚀📚
