# Challenge: conversor de moedas💱 

Este projeto é um **conversor de moedas em Java** que utiliza a [ExchangeRate API](https://www.exchangerate-api.com/) para obter as taxas de câmbio em tempo real.  
A aplicação exibe um menu interativo no terminal, permite que o usuário escolha a conversão desejada, insira o valor e receba o resultado da conversão.  

---

## Funcionalidades

- Conversão **Dólar (USD)** ↔ **Peso argentino (ARS)**
- Conversão **Dólar (USD)** ↔ **Real brasileiro (BRL)**
- Conversão **Dólar (USD)** ↔ **Peso colombiano (COP)**
- Exibição de mensagens interativas no terminal
- Loop contínuo até o usuário escolher a opção **7 (Sair)**
- Implementação **sem dependências externas** (apenas bibliotecas nativas do Java)

---

## Estrutura do Projeto

```
.
├── Conversor.java       # Classe responsável por acessar a API e calcular conversões
├── ConversorApp.java    # Classe principal com menu e interação com o usuário
├── README.md            # Documentação do projeto
```

---

## 🔑 Configuração da API

- Crie uma conta gratuita em [ExchangeRate API](https://www.exchangerate-api.com/)  
- Copie sua chave (API KEY)  
- No arquivo **Conversor.java**, substitua:

```java
private static final String API_KEY = "SUA_CHAVE";
```

pela sua chave real.

---

## Exemplo de Uso

```
****************************************
Seja bem-vindo/a ao Conversor de Moeda =]
****************************************
1) Dólar => Peso argentino
2) Peso argentino => Dólar
3) Dólar => Real brasileiro
4) Real brasileiro => Dólar
5) Dólar => Peso colombiano
6) Peso colombiano => Dólar
7) Sair
Escolha uma opção válida: 3
Digite o valor que deseja converter: 100
Valor 100.00 [USD] corresponde ao valor final de 530.25 [BRL]
```

---

## Observações

- É necessário estar conectado à **Internet** para obter as taxas de câmbio em tempo real.  
- Caso queira testar **offline**, basta adaptar o código para usar taxas fixas.  

---

Desenvolvido como parte da formação backend da ONE em parceria com a Alura
