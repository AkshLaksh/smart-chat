# Smart Chat — Spring AI + Ollama

A production-style AI chat microservice built with Spring Boot and Spring AI.

## Features
- REST chat endpoint with LLM response
- SSE streaming endpoint — tokens arrive in real time
- Conversation memory — context maintained per session
- Powered by Ollama (llama3.2) — runs fully locally

## Tech Stack
- Java 21
- Spring Boot 3.3.5
- Spring AI 1.0.0-M3
- Ollama (llama3.2)

## API Endpoints

### Chat
POST /api/chat
{
  "message": "Your question here",
  "sessionId": "user-1"
}

### Streaming Chat
POST /api/chat/stream
{
  "message": "Your question here",
  "sessionId": "user-1"
}

## Architecture
ChatController → ChatService → Spring AI ChatClient → Ollama (llama3.2)
