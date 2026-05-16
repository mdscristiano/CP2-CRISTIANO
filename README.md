# 🎵 Sistema de Streaming de Música

## 📋 Funcionalidades
* Cadastro e gerenciamento de usuários (Free e Premium).
* Catálogo de músicas.
* Criação de playlists personalizadas e automáticas.
* Sistema de reprodução e simulação de download (exclusivo Premium).
* Histórico de reprodução e estatísticas de uso do sistema.

## 🏗️ Arquitetura
O sistema foi estruturado utilizando os 4 pilares da Programação Orientada a Objetos:
* **Abstração & Encapsulamento:** Utilização de classes abstratas (`ItemReproducao`), interfaces (`Reproduzivel`, `Baixavel`) e modificadores de acesso (`private`, `protected`). Atributos são validados em pacotes utilitários.
* **Herança:** A hierarquia de usuários herda da classe base `Usuario` para `UsuarioFree` e `UsuarioPremium`. Playlists específicas herdam de `Playlist`.
* **Polimorfismo:** Métodos sobrescritos (`@Override`) como `reproduzirMusica()` tratam a reprodução de forma diferente dependendo do tipo de usuário (com ou sem anúncios, alta qualidade). O sistema lida com diferentes objetos como um tipo comum através das interfaces.
* **Pacotes:** Organização profissional (`br.com.streaming.*`) separando classes de Modelo, Serviço, Utilidades e Principal.

## 🚀 Como Executar
1. Certifique-se de ter o JDK (Java Development Kit) instalado.
2. Compile as classes respeitando a hierarquia de pacotes.
3. Execute a classe principal `br.com.streaming.principal.StreamingMusica` no console da sua IDE preferida.

## 👤 Autor
- Nome: Cristiano Souza Santos
- RA: 445689385

## 📅 Histórico
* CP1: Modelagem inicial de classes.
* CP2: Implementação de herança básica.
* CP3: Encapsulamento e validações.
* CP4: Polimorfismo e @Override.
* CP5: Refatoração do fluxo de usuários.
* CP6: Arquitetura de pacotes, Interfaces e Classes Abstratas.
