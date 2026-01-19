# 🚀 QUICK START - Começar Agora!

## Passo a Passo Rápido

### 1️⃣ Iniciar o Servidor

Execute o arquivo batch:
```bash
run-dev.bat
```

Aguarde até ver a mensagem:
```
__  ____  __  _____   ___  __ ____  ______
 --/ __ \/ / / / _ | / _ \/ //_/ / / / __/
 -/ /_/ / /_/ / __ |/ , _/ ,< / /_/ /\ \
--\___\_\____/_/ |_/_/|_/_/|_|\____/___/
                               
INFO  [io.quarkus] (Quarkus Main Thread) simulator-jcp-21 1.0.0-SNAPSHOT on JVM started in X.XXXs. Listening on: http://localhost:8080
```

### 2️⃣ Acesse a Interface Web

Abra seu navegador em: **http://localhost:8080**

### 3️⃣ Crie Seu Primeiro Simulado!

1. Escolha quantas questões quer (ex: 5)
2. Selecione uma categoria (ou deixe "Todas")
3. Selecione dificuldade (ou deixe "Todas")
4. Clique em "🚀 Iniciar Simulado"
5. Responda as questões
6. Veja seu resultado!

## 📱 Exemplo Prático Via API

Se preferir usar a API diretamente:

**PowerShell (Windows)**:
```powershell
# Criar um simulado com 3 questões
$body = @{
    numberOfQuestions = 3
    category = "Java"
    difficulty = "Fácil"
} | ConvertTo-Json

$response = Invoke-RestMethod -Uri "http://localhost:8080/api/simulator/create" -Method POST -ContentType "application/json" -Body $body

# Ver o simulado criado
$response | ConvertTo-Json -Depth 10
```

## 🎯 Categorias Disponíveis

- **Java**: POO, JVM, Collections, Streams
- **Algoritmos**: Estruturas de dados, complexidade, ordenação
- **Banco de Dados**: SQL, normalização, transações

## 🎚️ Níveis de Dificuldade

- **Fácil**: Conceitos básicos
- **Médio**: Conceitos intermediários
- **Difícil**: Conceitos avançados

## 💡 Dicas Rápidas

✅ Você pode criar simulados de **1 a 20 questões**
✅ Deixe categoria/dificuldade em branco para **misturar todas**
✅ Cada simulado tem um **ID único** que você pode usar depois
✅ A interface web é **totalmente responsiva** (funciona no celular!)

## 🎨 Preview da Interface

```
╔════════════════════════════════════════╗
║     📝 Sistema de Simulados            ║
╠════════════════════════════════════════╣
║  Número de Questões: [5        ]       ║
║  Categoria: [Java            ▼]        ║
║  Dificuldade: [Médio         ▼]        ║
║                                        ║
║      [🚀 Iniciar Simulado]             ║
╚════════════════════════════════════════╝
```

## 🏃 Começando Agora Mesmo

**Opção Mais Rápida - Interface Web:**
1. Execute: `run-dev.bat`
2. Abra: http://localhost:8080
3. Pronto! Comece a fazer simulados!

**Opção Console (sem navegador):**
1. Execute: `.\mvnw.cmd compile`
2. Execute: `java -cp target/classes org.douglas.SimuladorConsoleApp`
3. Siga as instruções no terminal!

## ❓ Precisa de Ajuda?

Consulte o arquivo **GUIA_COMPLETO.md** para:
- Documentação completa da API
- Exemplos avançados
- Como adicionar novas questões
- Troubleshooting

---

**Vamos começar? Execute `run-dev.bat` agora!** 🎓🚀
