# Fake Kafka com JSF

Uma implementação **simples e didática** de como ficaria um fluxo de **upload de arquivo `.txt` via JSF**, enviando os registros para um **Kafka Producer** e consumindo-os em tempo real no **Kafka Consumer**, exibindo na página conforme forem sendo processados.

---

## 🔹 Visão Geral

Este projeto tem como objetivo **simular** um fluxo de mensagens semelhante ao Kafka, utilizando:

- **JSF** para upload e exibição em tela.
- **Broker fictício** com `BlockingQueue` para armazenar e disponibilizar mensagens.
- **Producer** para enviar mensagens ao broker.
- **Consumer** para processar mensagens em tempo real, rodando em uma thread separada.
- **PrimeFaces** para upload e atualização da interface.

---

## 🔹 Componentes

### 🗄️ Broker
- Simula um **broker Kafka** utilizando `BlockingQueue`.
- Permite que múltiplas threads insiram (`put`) e consumam (`take`) mensagens de forma segura.
- Usa `LinkedBlockingQueue`, que pode ter **tamanho dinâmico** ou **limite fixo**.

### 🚀 Producer
- Responsável por enviar mensagens para o broker.

### 📥 Consumer
- Consome mensagens em **loop contínuo** numa thread separada.
- Incrementa um contador (`AtomicInteger`) para exibir em tempo real a quantidade de mensagens processadas.

### 📂 Bean JSF
- Faz o upload do arquivo `.txt`.
- Lê linha a linha e envia cada registro para o Producer.
- Inicia o Consumer em uma **thread separada**, permitindo que a UI continue responsiva.
- Compartilha o contador de mensagens processadas entre o bean e o consumer.

### 🖥️ Página XHTML
- Upload de arquivo via **PrimeFaces**.
- Exibição em tempo real da contagem de mensagens processadas usando `<p:poll>`.
- Atualização automática a cada 0.5 segundos.

---

## 🔹 Funcionamento do Fluxo

1. O usuário faz **upload de um arquivo `.txt`** com várias linhas.
2. Cada linha é enviada ao **Producer**, que repassa para o **Broker**.
3. O **Consumer** lê as mensagens do Broker e as processa em uma **thread separada**.
4. O **contador em tempo real** é atualizado na página JSF utilizando AJAX + `<p:poll>`.

---

## 🔹 Conceitos Relevantes

- **BlockingQueue**  
  Interface do Java que permite operações **bloqueantes**:
  - `take()` → bloqueia até existir um elemento.
  - `put(E e)` → bloqueia se a fila estiver cheia.

- **Thread.currentThread().interrupt()**  
  Boa prática para preservar a **flag de interrupção** quando uma thread é interrompida durante operações bloqueantes.

- **AtomicInteger**  
  Usado para garantir segurança em **concorrência** no contador de mensagens processadas.