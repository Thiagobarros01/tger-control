# Exemplos de Requisições (JSON)

## Autenticação

POST /api/auth/login

```json
{
  "email": "admin@empresa.com",
  "senha": "123456"
}
```

## Usuário (Configuração)

POST /api/configuracao/usuarios

```json
{
  "nome": "Ana Souza",
  "rg": "12.345.678-9",
  "cpf": "123.456.789-10",
  "endereco": "Rua A, 123",
  "cep": "01010-000",
  "cidade": "São Paulo",
  "uf": "SP",
  "email": "ana.souza@empresa.com",
  "senha": "123456",
  "ativo": true,
  "roles": ["OPERADOR"]
}
```

PUT /api/configuracao/usuarios/{id}

```json
{
  "nome": "Ana Souza",
  "rg": "12.345.678-9",
  "cpf": "123.456.789-10",
  "endereco": "Rua A, 123",
  "cep": "01010-000",
  "cidade": "São Paulo",
  "uf": "SP",
  "email": "ana.souza@empresa.com",
  "senha": "123456",
  "ativo": true,
  "roles": ["OPERADOR"]
}
```

## Empresa (Configuração)

POST /api/configuracao/empresas

```json
{
  "descricao": "Empresa XPTO",
  "cnpj": "12.345.678/0001-90"
}
```

## Equipamento (TI)

POST /api/ti/equipamentos

```json
{
  "descricao": "Notebook Dell 5400",
  "tipoEquipamento": "NOTEBOOK",
  "setor": "Financeiro",
  "responsavelId": 2,
  "ip": "192.168.0.10",
  "ativo": true,
  "terceirizado": false,
  "imei": null,
  "ram": "16GB",
  "memoriaInterna": "512GB SSD",
  "adicionais": "Carregador extra",
  "status": "USADO",
  "valor": 5500.00
}
```

GET /api/ti/equipamentos?descricao=notebook&status=USADO&ativo=true&page=0&size=20

## Contrato/Termo (TI)

POST /api/ti/contratos-termos

```json
{
  "tipoTermo": "COMODATO",
  "responsavelId": 2,
  "equipamentoId": 10,
  "status": "ATIVO",
  "dataInicio": "2026-01-10",
  "dataFim": "2027-01-10"
}
```

GET /api/ti/contratos-termos?status=ATIVO&responsavelId=2&page=0&size=20
