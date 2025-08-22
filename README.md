# 📋 Beneficiário API

API REST desenvolvida com Spring Boot para gerenciamento de beneficiários e seus documentos.

---

## 🚀 Funcionalidades

### 🔹 Beneficiário

- **`POST /beneficiario`**  
  Cadastra um novo beneficiário com seus documentos.

- **`GET /beneficiario?id={id}`**  
  Retorna os dados de um beneficiário específico.

- **`PUT /beneficiario?id={id}`**  
  Atualiza os dados de um beneficiário existente.

- **`DELETE /beneficiario?id={id}`**  
  Remove um beneficiário pelo ID.

### 🔹 Documento

- **`GET /documento?id={beneficiarioId}`**  
  Lista todos os documentos vinculados ao beneficiário informado.

---

## 📦 Exemplo de Requisição

### Criar Beneficiário
```json
{
  "nome": "João Silva",
  "telefone": "11999999999",
  "dataNascimento": "1990-05-20",
  "documentosBeneficiario": [
    {
      "tipoDocumento": "RG",
      "descricao": "Documento de identidade",
      "dataInclusao": "2025-08-20"
    }
  ]
}

### Resposta Esperada:

{
  "id": 1,
  "nome": "João Silva",
  "telefone": "11999999999",
  "dataNascimento": "1990-05-20",
  "documentosBeneficiario": [...]
}


🛠️ ### Tecnologias Utilizadas
Java 17+
Spring Boot
Spring Web
Spring Data JPA
Lombok
Maven
PostgreSQL

# Clonar o repositório
git clone https://github.com/seu-usuario/beneficiario-api.git

# Acessar o diretório
cd beneficiario-api

# Executar com Maven
./mvnw spring-boot:run

