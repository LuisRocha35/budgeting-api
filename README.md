# 💰 Budgeting API Conversacional com Spring AI

## 📌 Sobre o Projeto
Este projeto é a entrega final da trilha de Spring Boot da **Digital Innovation One (DIO)**. O objetivo da aplicação é modernizar o registro de transações financeiras utilizando recursos de **Inteligência Artificial**.

Em vez de preencher formulários manuais, o usuário envia um arquivo de áudio relatando um gasto (ex: *"Gastei 50 reais na farmácia"*). A aplicação orquestra a transcrição desse áudio, utiliza LLMs para interpretar a intenção e executa funções reais no backend para persistir os dados no banco de dados.

## 🚀 A Melhoria Implementada (Minha Evolução)
Para ir além do escopo inicial da trilha, adicionei uma nova habilidade para a Inteligência Artificial utilizando o padrão **Tool Calling**.

*   **Novo Use Case (`CalculateCategoryTotalUseCase`):** Criei uma nova ferramenta que permite à IA não apenas inserir gastos, mas também responder a consultas financeiras complexas.
*   **Como funciona:** Agora, ao enviar um áudio perguntando *"Quanto eu já gastei com mercado no total?"*, o Spring AI identifica a intenção, aciona essa nova classe, busca todas as transações daquela categoria no banco de dados e devolve o valor somado e formatado para o usuário.

## ⚙️ Arquitetura e Fluxo
A aplicação segue os princípios do **Domain-Driven Design (DDD)** e **Clean Architecture**, isolando a regra de negócio das integrações de infraestrutura.

O fluxo de processamento de áudio ocorre da seguinte forma:
1. O cliente faz o upload de um arquivo `.m4a` ou `.mp3`.
2. A API utiliza o `TranscriptionModel` para converter a fala em texto.
3. O `ChatClient` aciona a IA, que seleciona a ferramenta (`@Tool`) adequada com base na intenção do usuário.
4. O Use Case selecionado (`PersistTransaction`, `ListTransactions` ou o novo `CalculateCategoryTotal`) interage com o MariaDB.
5. O texto de resposta final é convertido de volta em áudio via `TextToSpeechModel` e devolvido ao usuário.

## 🛠️ Tecnologias Utilizadas
*   **Linguagem:** Java 21
*   **Framework Base:** Spring Boot (Web, Data JPA)
*   **Inteligência Artificial:** Spring AI (OpenAI para STT, TTS e Chat)
*   **Banco de Dados:** MariaDB rodando em container Docker
*   **Gerenciador de Dependências:** Gradle

## 💻 Como Executar o Projeto

**Pré-requisitos:**
*   Docker e Docker Compose instalados.
*   Java 21 instalado no ambiente.
*   Uma chave válida da OpenAI (`OPENAI_API_KEY`).

**Passo a passo:**
1. Clone este repositório.
2. Na raiz do projeto, suba o container do banco de dados:
   ```bash
   docker compose up -d