# 🎬 Sistema de Ingressos para Cinema

> Projeto desenvolvido em **Java** para praticar os conceitos de **Herança**, **Polimorfismo**, **Classes Abstratas** e **Sobrescrita de Métodos**.

---

## 📖 Sobre o Projeto

Este projeto simula um sistema de venda de ingressos para um cinema.

O usuário informa:

- 🎥 Nome do filme
- 🌎 Idioma (Dublado ou Legendado)
- 💰 Valor do ingresso
- 🎟️ Quantidade de ingressos
- 👨‍👩‍👧‍👦 Tipo de ingresso

O sistema calcula automaticamente o valor final conforme o tipo de ingresso escolhido.

---

## ✨ Funcionalidades

✅ Cadastro do filme

✅ Escolha entre filme dublado ou legendado

✅ Cálculo de Meia-Entrada

✅ Cálculo de Ingresso Família

✅ Desconto automático de **5%** para famílias com mais de **3 pessoas**

✅ Exibição de todas as informações da compra

---

## 🧠 Conceitos utilizados

- ☕ Java
- 🧬 Herança
- 🎭 Polimorfismo
- 📦 Classes Abstratas
- 🔁 Sobrescrita de Métodos (`@Override`)
- 🔒 Encapsulamento
- 📥 Scanner
- 🧩 Métodos
- 🏗️ Orientação a Objetos

---

## 📂 Estrutura do Projeto

```text
📦 Exercicio1
 ┣ 📜 Cinema.java
 ┣ 📜 Ingresso.java
 ┣ 📜 Meia.java
 ┗ 📜 Familia.java
```

---

## 🎟️ Tipos de ingresso

### 🟢 Meia Entrada

✔️ Calcula metade do valor total dos ingressos.

**Exemplo**

Preço unitário: **R$ 40,00**

Quantidade: **2**

Valor total: **R$ 80,00**

💵 Valor a pagar: **R$ 40,00**

---

### 👨‍👩‍👧‍👦 Ingresso Família

Calcula:

```
Preço × Quantidade
```

Se houver mais de **3 pessoas**, aplica:

🎁 **5% de desconto**

**Exemplo**

Preço unitário: **R$ 40,00**

Quantidade: **4**

Valor total: **R$ 160,00**

Desconto: **5%**

💵 Valor a pagar: **R$ 152,00**

---

## ▶️ Como executar

Clone o projeto:

```bash
git clone https://github.com/DanySanches/Cinema.git
```

Entre na pasta:

```bash
cd Cinema
```

Execute a classe:

```text
Cinema.java
```

---

## 💻 Exemplo de execução

```text
Digite o nome do filme:
Superman

O filme é Dublado ou Legendado?
Dublado

Digite o valor do ingresso:
40

Digite a quantidade de ingressos:
2

Digite o tipo de ingresso (Meia/Família):
Meia

==========================
🎬 INGRESSO DO CINEMA
==========================

Filme: Superman
Idioma: Dublado
Tipo: Meia
Quantidade: 2
Preço unitário: R$ 40.00
Valor total: R$ 80.00
Valor a pagar: R$ 40.00

🍿 Bom filme!
```

---

## 🚀 Tecnologias

- ☕ Java
- 💡 IntelliJ IDEA
- 🐙 Git
- 🌐 GitHub

---

## 👩‍💻 Desenvolvido por

### Danielle Sanches

🎓 Tecnóloga em Desenvolvimento de Software Multiplataforma

🐞 Quality Assurance (QA)

🚀 Apaixonada por tecnologia, automação de testes e desenvolvimento Java.

---

⭐ Se você gostou do projeto, deixe uma estrela no repositório!
