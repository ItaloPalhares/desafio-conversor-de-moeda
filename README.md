# 💱 Conversor de Moedas — Desafio Oracle ONE | Alura

Este projeto foi desenvolvido como parte do desafio proposto pela **Alura** no programa **Oracle Next Education (ONE)**.

O objetivo do desafio era criar uma aplicação capaz de **consumir a API pública [ExchangeRate-API](https://www.exchangerate-api.com/)**, realizando requisições específicas e manipulando as respostas JSON para apresentar resultados de forma clara e organizada.

---

## Visão Geral

Decidi ir além do proposto e desenvolver **uma API completa** em **Spring Boot**, responsável por:
- Consumir e tratar as respostas da ExchangeRate-API;
- Aplicar **cache local** para reduzir chamadas externas e aumentar a performance;
- Disponibilizar endpoints REST documentados com **Swagger/OpenAPI**;
- Enviar os dados processados para uma interface gráfica criada em **JavaFX**.

Dessa forma, a aplicação une backend + frontend Java em um único projeto, servindo tanto para estudo quanto para demonstração prática de boas práticas de arquitetura e integração.

---

## 🧩 Estrutura do Projeto

O projeto segue o padrão **MVC (Model–View–Controller)**:

- **Model:** Classes DTOs e Records responsáveis por mapear as respostas JSON da API.
- **Controller:** Endpoints REST (`/api/currency`) que consomem os serviços e retornam as conversões.
- **Service:** Camada de lógica principal, que chama a API externa, trata os dados e aplica o cache.
- **View:** Interface visual criada em **JavaFX**, com elementos estilizados via **CSS**.

---

## 🖥️ Interface (JavaFX)

### 📊 Top 5 Moedas Mais Valorizadas

<img width="479" height="365" alt="cotacaopng" src="https://github.com/user-attachments/assets/41267f7d-7f41-4391-bfae-8be164347b75" />

O painel inicial exibe as **cinco moedas mais populares em relação ao dólar (USD)**, com base nas taxas mais recentes obtidas da API.

---

### 🔄 Conversão de Moedas

<img width="479" height="365" alt="fromToConpng" src="https://github.com/user-attachments/assets/b277df26-0f59-4fa7-97bf-67d56e3aa6fe" />

Nesta tela, você pode:
- Selecionar a moeda de origem e destino;
- Inserir o valor desejado;
- Clicar em **“Converter”** para visualizar o resultado calculado.

---

### 💰 Resultado da Conversão

<img width="479" height="365" alt="result" src="https://github.com/user-attachments/assets/7ed686e0-cb85-4152-be0e-e0ea30aaadd0" />

Após clicar em **Converter**, o valor convertido é exibido no painel inferior, junto com a taxa de câmbio utilizada.

---

## ⚙️ Configuração da API Key

Para que a API funcione corretamente, é necessário definir uma **variável de ambiente** com o nome:

```
EXCHANGE_API_KEY
```

ou, alternativamente, inserir diretamente sua chave dentro do arquivo `application.yml`, substituindo a variável:

```yaml
exchangerate:
  api:
    base-url: https://v6.exchangerate-api.com/v6
    APIkey: ${EXCHANGE_API_KEY}
```

🔑 Você pode gerar sua chave gratuita em:  
➡️ [https://www.exchangerate-api.com/](https://www.exchangerate-api.com/)

---

## 📚 Documentação (Swagger/OpenAPI)

A aplicação possui **documentação automática** gerada pelo **springdoc-openapi**, acessível em tempo de execução:

- **Swagger UI:** [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)  
- **OpenAPI JSON:** [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)


Lá é possível testar os endpoints, verificar as requisições e respostas, e explorar a estrutura da API sem precisar usar ferramentas externas como o Insomnia ou Postman.

---

## 🛠️ Tecnologias Utilizadas

| Camada | Tecnologias |
|:--------|:-------------|
| **Backend** | Java 21, Spring Boot 3.5.6 |
| **Cliente HTTP** | WebClient (Spring WebFlux) |
| **Cache** | Caffeine |
| **Frontend** | JavaFX + CSS |
| **Documentação** | Swagger / OpenAPI (springdoc) |
| **Build Tool** | Maven |

---

## 🧠 Sobre o Desenvolvimento

- Implementa **cache local** para evitar chamadas repetidas à ExchangeRate-API;  
- Faz uso do **WebClient** para requisições assíncronas e eficientes;  
- Aplica boas práticas de **injeção de dependências** e **injeção de configuração** via YAML;  
- Interface criada com **JavaFX**, permitindo uso offline após obter os dados iniciais;  
- Código totalmente compatível com **Java 21**.

---

---

## 📜 Licença

Este projeto foi desenvolvido exclusivamente para fins educacionais como parte do programa **Oracle ONE | Alura**.  
Sinta-se à vontade para estudar, adaptar e evoluir o código.

---

