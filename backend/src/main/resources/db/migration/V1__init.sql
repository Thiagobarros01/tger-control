CREATE TABLE usuario (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    rg VARCHAR(30),
    cpf VARCHAR(20) UNIQUE,
    endereco VARCHAR(255),
    cep VARCHAR(15),
    cidade VARCHAR(100),
    uf VARCHAR(2),
    email VARCHAR(150) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    ativo BOOLEAN NOT NULL,
    data_criacao TIMESTAMPTZ NOT NULL,
    data_atualizacao TIMESTAMPTZ,
    usuario_criacao VARCHAR(120),
    usuario_atualizacao VARCHAR(120)
);

CREATE TABLE usuario_roles (
    usuario_id BIGINT NOT NULL,
    role VARCHAR(30) NOT NULL,
    CONSTRAINT fk_usuario_roles_usuario FOREIGN KEY (usuario_id) REFERENCES usuario(id)
);

CREATE TABLE empresa (
    id BIGSERIAL PRIMARY KEY,
    descricao VARCHAR(200) NOT NULL,
    cnpj VARCHAR(20) NOT NULL UNIQUE,
    data_criacao TIMESTAMPTZ NOT NULL,
    data_atualizacao TIMESTAMPTZ,
    usuario_criacao VARCHAR(120),
    usuario_atualizacao VARCHAR(120)
);

CREATE TABLE equipamento (
    id BIGSERIAL PRIMARY KEY,
    descricao VARCHAR(200) NOT NULL,
    tipo_equipamento VARCHAR(30) NOT NULL,
    setor VARCHAR(100),
    responsavel_id BIGINT,
    ip VARCHAR(50),
    ativo BOOLEAN NOT NULL,
    terceirizado BOOLEAN NOT NULL,
    imei VARCHAR(50),
    ram VARCHAR(50),
    memoria_interna VARCHAR(50),
    adicionais VARCHAR(500),
    status VARCHAR(30) NOT NULL,
    valor NUMERIC(12,2),
    data_criacao TIMESTAMPTZ NOT NULL,
    data_atualizacao TIMESTAMPTZ,
    usuario_criacao VARCHAR(120),
    usuario_atualizacao VARCHAR(120),
    CONSTRAINT fk_equipamento_responsavel FOREIGN KEY (responsavel_id) REFERENCES usuario(id)
);

CREATE TABLE contrato_termo (
    id BIGSERIAL PRIMARY KEY,
    tipo_termo VARCHAR(30) NOT NULL,
    responsavel_id BIGINT NOT NULL,
    equipamento_id BIGINT NOT NULL,
    status VARCHAR(30) NOT NULL,
    data_inicio DATE,
    data_fim DATE,
    data_criacao TIMESTAMPTZ NOT NULL,
    data_atualizacao TIMESTAMPTZ,
    usuario_criacao VARCHAR(120),
    usuario_atualizacao VARCHAR(120),
    CONSTRAINT fk_contrato_responsavel FOREIGN KEY (responsavel_id) REFERENCES usuario(id),
    CONSTRAINT fk_contrato_equipamento FOREIGN KEY (equipamento_id) REFERENCES equipamento(id)
);
