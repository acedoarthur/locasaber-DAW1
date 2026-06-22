-- Sequências e tabela de livro
CREATE SEQUENCE livro_codigo_seq START 1 INCREMENT 1;

CREATE TABLE livro (
    codigo      BIGINT      NOT NULL DEFAULT nextval('livro_codigo_seq'),
    titulo      VARCHAR(255) NOT NULL,
    autor       VARCHAR(255) NOT NULL,
    categoria   VARCHAR(100) NOT NULL,
    status      VARCHAR(10)  NOT NULL DEFAULT 'ATIVO',
    CONSTRAINT pk_livro PRIMARY KEY (codigo)
);

-- Sequências e tabela de exemplar
CREATE SEQUENCE exemplar_codigo_seq START 1 INCREMENT 1;

CREATE TABLE exemplar (
    codigo       BIGINT      NOT NULL DEFAULT nextval('exemplar_codigo_seq'),
    codigo_livro BIGINT      NOT NULL,
    status       VARCHAR(10) NOT NULL DEFAULT 'ATIVO',
    CONSTRAINT pk_exemplar    PRIMARY KEY (codigo),
    CONSTRAINT fk_exemplar_livro FOREIGN KEY (codigo_livro) REFERENCES livro (codigo)
);

-- Sequências e tabela de papel
CREATE SEQUENCE papel_codigo_seq START 1 INCREMENT 1;

CREATE TABLE papel (
    codigo BIGINT       NOT NULL DEFAULT nextval('papel_codigo_seq'),
    nome   VARCHAR(100) NOT NULL,
    CONSTRAINT pk_papel PRIMARY KEY (codigo)
);

-- Sequências e tabela de usuario
CREATE SEQUENCE usuario_codigo_seq START 1 INCREMENT 1;

CREATE TABLE usuario (
    codigo       BIGINT       NOT NULL DEFAULT nextval('usuario_codigo_seq'),
    nome         VARCHAR(255) NOT NULL,
    email        VARCHAR(255) NOT NULL,
    senha        VARCHAR(255) NOT NULL,
    nome_usuario VARCHAR(100) NOT NULL,
    ativo        BOOLEAN      NOT NULL DEFAULT TRUE,
    CONSTRAINT pk_usuario PRIMARY KEY (codigo)
);

-- Tabela de junção usuario_papel (ManyToMany)
CREATE TABLE usuario_papel (
    codigo_usuario BIGINT NOT NULL,
    codigo_papel   BIGINT NOT NULL,
    CONSTRAINT pk_usuario_papel PRIMARY KEY (codigo_usuario, codigo_papel),
    CONSTRAINT fk_up_usuario    FOREIGN KEY (codigo_usuario) REFERENCES usuario (codigo),
    CONSTRAINT fk_up_papel      FOREIGN KEY (codigo_papel)   REFERENCES papel   (codigo)
);

-- Sequências e tabela de emprestimo
CREATE SEQUENCE emprestimo_codigo_seq START 1 INCREMENT 1;

CREATE TABLE emprestimo (
    codigo          BIGINT      NOT NULL DEFAULT nextval('emprestimo_codigo_seq'),
    codigo_usuario  BIGINT      NOT NULL,
    codigo_exemplar BIGINT      NOT NULL,
    data_emprestimo DATE        NOT NULL,
    data_devolucao  DATE,
    status          VARCHAR(15) NOT NULL DEFAULT 'ATIVO',
    CONSTRAINT pk_emprestimo          PRIMARY KEY (codigo),
    CONSTRAINT fk_emprestimo_usuario  FOREIGN KEY (codigo_usuario)  REFERENCES usuario  (codigo),
    CONSTRAINT fk_emprestimo_exemplar FOREIGN KEY (codigo_exemplar) REFERENCES exemplar (codigo)
);
