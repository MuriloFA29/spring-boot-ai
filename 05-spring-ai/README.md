# DIO Spring Boot - Final Project 05: Spring AI (budgeting)

## Introduction

This final module applies Spring AI in a budgeting API while preserving the same layered architecture used across the track.

The goal is to integrate AI capabilities without bypassing domain and use case boundaries.

## Code Context

The project processes voice commands to create and query financial transactions.

Primary flow:

1. Client uploads an audio file.
2. Audio is transcribed into text.
3. The model selects an application tool/use case.
4. The use case persists or queries transaction data.
5. The final response is converted to audio.

## Project Structure

- `src/main/java/dio/budgeting/domain`
  - Domain model and repository contract.
- `src/main/java/dio/budgeting/application`
  - Use cases used by both REST and AI tool calling.
- `src/main/java/dio/budgeting/infrastructure`
  - HTTP adapters, JPA adapters, and integration glue.

## Module-Specific Topics

### Speech-to-text

- Uses `TranscriptionModel` for audio transcription.
- Model settings are configured in `application.properties`.

### Tool calling

- `ChatClient` registers use-case tools.
- `@Tool` methods expose business capabilities to the model.

### Text-to-speech

- `TextToSpeechModel` produces MP3 output from final text.
- AI endpoint returns generated audio.

## Spring AI Documentation

- Spring AI Reference: https://docs.spring.io/spring-ai/reference/index.html
- ChatModel API: https://docs.spring.io/spring-ai/reference/api/chatmodel.html
- ChatClient API: https://docs.spring.io/spring-ai/reference/api/chatclient.html
- Tools API: https://docs.spring.io/spring-ai/reference/api/tools.html
- Audio Transcriptions API: https://docs.spring.io/spring-ai/reference/api/audio/transcriptions.html
- Audio Speech API: https://docs.spring.io/spring-ai/reference/api/audio/speech.html

## Shared Architecture References

Common architecture concepts are documented in the root README:

- [DDD layers](../README.md#ddd-layered-architecture)
- [Class vs record](../README.md#java-class-vs-java-record-in-domain-modeling)
- [Strong typed identifiers](../README.md#strong-typed-identifiers)
- [Repository pattern](../README.md#repository-pattern)
- [Use cases and Clean Architecture](../README.md#use-cases-and-clean-architecture)
- [Docker Compose support](../README.md#docker-compose-support-in-development)

## How to Run

Set your OpenAI API key:

```bash
export OPENAI_API_KEY="your_api_key_here"
```

Run the application and tests:

```bash
./gradlew bootRun
./gradlew test

## Melhoria Implementada

- Validação de entrada em `PersistTransactionUseCase` e em `TransactionController` para garantir que `description` não seja vazia, `amount` seja maior que zero e `category` esteja presente.
- Adicionado teste unitário `PersistTransactionUseCaseTest` cobrindo caminho inválido (amount <= 0) e caminho válido.

Para executar o novo teste específico:

```powershell
./gradlew.bat test --tests "dio.budgeting.PersistTransactionUseCaseTest"
```

Observação: o ambiente de build usa a versão Java configurada no `JAVA_HOME` do sistema. Caso encontre erro relacionado ao toolchain, ajuste sua instalação JDK ou remova/alterne o bloco `java.toolchain` em `build.gradle`.
```

## Notes

- Educational final project focused on AI plus architectural discipline.
- External provider integration tests may require active credentials.

## O Que Entregar

Dê um fork no repositório original ou crie um repositório novo no GitHub contendo a sua versão deste projeto. No `README.md` do seu repositório inclua as informações abaixo (já estão preenchidas neste arquivo como exemplo):

- O que o projeto faz;
- Como executar a aplicação;
- Qual melhoria você implementou;
- Quais tecnologias foram usadas;
- Como testar o fluxo principal;
- O que você aprendeu durante o desafio.

Inclua prints, exemplos de requisições, testes ou anotações, se tiver — isso ajuda a demonstrar seu processo de aprendizagem.

## Entrega — Conteúdo deste repositório

- O que o projeto faz: API de orçamento que integra recursos de IA (transcrição de áudio, entendimento por ChatClient, tool calling e síntese de voz) mantendo camadas limpas (domain, application, infrastructure).

- Como executar a aplicação:

  1. Configure sua chave de API do provedor (ex.: OpenAI):

     ```powershell
     setx OPENAI_API_KEY "sua_chave_aqui"
     ```

  2. Execute a aplicação:

     ```powershell
     ./gradlew.bat bootRun
     ```

  3. Para executar os testes:

     ```powershell
     ./gradlew.bat test
     ```

- Melhoria implementada: Validações de entrada antes de persistir transações (camada de use case e controller) e testes unitários cobrindo casos inválidos e válidos.

- Tecnologias usadas:

  - Spring Boot
  - Spring AI (ChatClient, TranscriptionModel, TextToSpeechModel)
  - Spring Data JPA
  - Lombok
  - Gradle
  - JUnit 5 + Mockito (testes)

- Como testar o fluxo principal (exemplos):

  1) Criar uma transação via REST:

     ```bash
     curl -X POST http://localhost:8080/transactions \
       -H "Content-Type: application/json" \
       -d '{"description":"Almoço","category":"GROCERIES","amount":4500}'
     ```

  2) Usar o endpoint AI (envio de áudio) — requer `OPENAI_API_KEY` configurada e um arquivo de áudio compatível:

     ```bash
     curl -X POST http://localhost:8080/transactions/ai \
       -F file=@./audio/sample.wav --output resposta.mp3
     ```

  3) Rodar o teste unitário específico criado:

     ```powershell
     ./gradlew.bat test --tests "dio.budgeting.PersistTransactionUseCaseTest"
     ```

- Arquivos importantes alterados:

  - [src/main/java/dio/budgeting/infrastructure/http/TransactionController.java](src/main/java/dio/budgeting/infrastructure/http/TransactionController.java) — validação de entrada e tratamento de `BAD_REQUEST`.
  - [src/main/java/dio/budgeting/application/PersistTransactionUseCase.java](src/main/java/dio/budgeting/application/PersistTransactionUseCase.java) — validações antes de persistir.
  - [test/java/dio/budgeting/PersistTransactionUseCaseTest.java](test/java/dio/budgeting/PersistTransactionUseCaseTest.java) — testes unitários adicionados.

- O que aprendi (resumo):

  - Como integrar Spring AI com a aplicação mantendo limites claros entre camadas;
  - Como expor `@Tool` use-cases para o `ChatClient` e conectar o fluxo de tool calling;
  - Importância de validações no domínio/use case e de testes automatizados para garantir comportamento;
  - Cuidados com toolchains Java e como ajustar `build.gradle` para compatibilidade local.

## Resultado Esperado

Ao final, este repositório demonstra a integração de recursos de IA (transcrição, entendimento e síntese) com uma API real construída em Spring Boot. A melhoria proposta foi implementada e testada localmente (teste unitário). Para entrega final, faça fork e suba seu repositório no GitHub com este README preenchido e exemplos adicionais (prints, logs, requests) se desejar.
