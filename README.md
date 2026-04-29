# URL Shortener

## Descrição
API para encurtamento de URLs, permitindo transformar links longos em endereços curtos e fáceis de compartilhar. O projeto oferece limitação de requisições, tratamento global de erros, métricas para observabilidade e documentação interativa via Swagger.

## Funcionalidades
- Encurtamento de URLs
- Redirecionamento para a URL original
- Limite de requisições por IP (Rate Limiting)
- Tratamento global de erros
- Validação de URLs
- Observabilidade com métricas (Micrometer/Prometheus)
- Documentação Swagger/OpenAPI
- Testes automatizados com JUnit e Mockito

## Tecnologias Utilizadas
- Java 17+
- Spring Boot
- Maven
- Bucket4j (Rate Limiting)
- Micrometer & Prometheus (Métricas)
- Swagger/OpenAPI
- JUnit & Mockito

## Pré-requisitos
- Java 17 ou superior
- Maven 3.8+
- (Opcional) Docker para Prometheus/Grafana

## Instalação

```bash
# Clone o repositório
git clone https://github.com/seu-usuario/url-shortener.git
cd url-shortener

# Instale as dependências
mvn clean install
```

## Como rodar o servidor

```bash
# Inicie a aplicação Spring Boot
mvn spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`

## Principais Endpoints

| Método | Endpoint           | Descrição                                 |
|--------|--------------------|-------------------------------------------|
| POST   | /shorten           | Encurta uma URL                           |
| GET    | /{shortUrl}        | Redireciona para a URL original           |
| GET    | /actuator/health   | Health check da aplicação                 |
| GET    | /actuator/prometheus| Métricas para Prometheus                  |

## Documentação Swagger

Acesse a documentação interativa em:  
[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

