# ☎️ Sistema de Lista Telefônica – Java + JDBC + MySQL

## 📘 Sobre o Projeto
Este projeto tem como objetivo desenvolver um **sistema de lista telefônica** em **Java**, utilizando os princípios de **Programação Orientada a Objetos (POO)** e **JDBC** para integração com o banco de dados **MySQL**.  
O sistema permite realizar operações de **CRUD** (Criar, Ler, Atualizar e Excluir) sobre os contatos armazenados no banco.

---

## 🎯 Funcionalidades

✅ **Cadastrar contato** — Nome, Telefone, E-mail e Observação  
✅ **Listar contatos** — Exibe todos os contatos cadastrados  
✅ **Buscar contato por nome** — Pesquisa e exibe contatos pelo nome informado  
✅ **Atualizar contato** — Permite editar telefone, e-mail e observação  
✅ **Remover contato** — Exclui um contato do banco  
✅ **Sair do sistema**

---

## 🗄️ Banco de Dados

### Criação do Banco
```sql
CREATE DATABASE lista_telefonica;
USE lista_telefonica;

CREATE TABLE contato (
id INT AUTO_INCREMENT PRIMARY KEY,
nome VARCHAR(100) NOT NULL,
telefone VARCHAR(20) NOT NULL,
email VARCHAR(100),
observacao TEXT
);
````

---
## 🧰 Tecnologias Utilizadas

- Java 17+
- JDBC (Java Database Connectivity)
- MySQL 8+
- POO (Programação Orientada a Objetos)

--- 
## 🏁 Licença

Este projeto é de uso educacional e pode ser modificado livremente para fins de aprendizado.
