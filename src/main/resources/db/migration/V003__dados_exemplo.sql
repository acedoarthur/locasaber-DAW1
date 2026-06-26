-- =============================================================================
-- V003: Dados de exemplo — 5 usuários, 3 livros, 8 exemplares, 6 empréstimos
--
-- Todos os usuários de teste têm senha: admin123
-- Hash BCrypt: $2a$10$7nK6igV1J/WLe7k3Gw92QObSAQGVyX5x.xdHvavAy.cgdqSpIHyKK
--
-- Status dos exemplares:
--   DISPONIVEL → sem empréstimo ativo
--   EMPRESTADO → com empréstimo ativo
--   INATIVO    → retirado de circulação
-- =============================================================================

-- Alterar o valor padrão da coluna para refletir o novo enum
ALTER TABLE exemplar ALTER COLUMN status SET DEFAULT 'DISPONIVEL';

DO $$
DECLARE
    -- Usuários
    v_u_maria    BIGINT;
    v_u_joao     BIGINT;
    v_u_ana      BIGINT;
    v_u_lucas    BIGINT;
    v_u_carla    BIGINT;

    -- Papel ROLE_OPERADOR
    v_papel_op   BIGINT;

    -- Livros
    v_livro_aneis    BIGINT;
    v_livro_casmurro BIGINT;
    v_livro_sapiens  BIGINT;

    -- Exemplares
    v_ex1 BIGINT; -- O Senhor dos Anéis #1 — disponível (empréstimo finalizado)
    v_ex2 BIGINT; -- O Senhor dos Anéis #2 — disponível (nunca emprestado)
    v_ex3 BIGINT; -- O Senhor dos Anéis #3 — emprestado (empréstimo ativo)
    v_ex4 BIGINT; -- Dom Casmurro #1        — disponível (empréstimo finalizado)
    v_ex5 BIGINT; -- Dom Casmurro #2        — emprestado (empréstimo ativo)
    v_ex6 BIGINT; -- Sapiens #1             — emprestado (empréstimo ativo)
    v_ex7 BIGINT; -- Sapiens #2             — disponível (nunca emprestado)
    v_ex8 BIGINT; -- Sapiens #3             — disponível (empréstimo finalizado)

BEGIN

    -- =========================================================================
    -- Papel operador
    -- =========================================================================
    SELECT codigo INTO v_papel_op FROM papel WHERE nome = 'ROLE_OPERADOR';

    -- =========================================================================
    -- Usuários de teste
    -- =========================================================================
    INSERT INTO usuario (codigo, nome, email, senha, nome_usuario, ativo)
    VALUES (nextval('usuario_codigo_seq'), 'Arthur Acedo', 'arthur.acedo@email.com',
            '$2a$10$7nK6igV1J/WLe7k3Gw92QObSAQGVyX5x.xdHvavAy.cgdqSpIHyKK', 'arthuracedo', TRUE)
    RETURNING codigo INTO v_u_maria;

    INSERT INTO usuario (codigo, nome, email, senha, nome_usuario, ativo)
    VALUES (nextval('usuario_codigo_seq'), 'Maria Aparecida', 'maria.aparecida@email.com',
            '$2a$10$7nK6igV1J/WLe7k3Gw92QObSAQGVyX5x.xdHvavAy.cgdqSpIHyKK', 'mariaciss', TRUE)
    RETURNING codigo INTO v_u_joao;

    INSERT INTO usuario (codigo, nome, email, senha, nome_usuario, ativo)
    VALUES (nextval('usuario_codigo_seq'), 'Neymar Junior', 'neymar.junior@email.com',
            '$2a$10$7nK6igV1J/WLe7k3Gw92QObSAQGVyX5x.xdHvavAy.cgdqSpIHyKK', 'neymarjunior', TRUE)
    RETURNING codigo INTO v_u_ana;

    INSERT INTO usuario (codigo, nome, email, senha, nome_usuario, ativo)
    VALUES (nextval('usuario_codigo_seq'), 'Lionel Messi', 'lionel.messi@email.com',
            '$2a$10$7nK6igV1J/WLe7k3Gw92QObSAQGVyX5x.xdHvavAy.cgdqSpIHyKK', 'lionelmessi', TRUE)
    RETURNING codigo INTO v_u_lucas;

    INSERT INTO usuario (codigo, nome, email, senha, nome_usuario, ativo)
    VALUES (nextval('usuario_codigo_seq'), 'Cristiano Ronaldo', 'cristiano.ronaldo@email.com',
            '$2a$10$7nK6igV1J/WLe7k3Gw92QObSAQGVyX5x.xdHvavAy.cgdqSpIHyKK', 'cristianoronaldo', TRUE)
    RETURNING codigo INTO v_u_carla;

    INSERT INTO usuario_papel (codigo_usuario, codigo_papel) VALUES
    (v_u_maria, v_papel_op),
    (v_u_joao,  v_papel_op),
    (v_u_ana,   v_papel_op),
    (v_u_lucas, v_papel_op),
    (v_u_carla, v_papel_op);

    -- =========================================================================
    -- Livros
    -- =========================================================================
    INSERT INTO livro (codigo, titulo, autor, categoria, status)
    VALUES (nextval('livro_codigo_seq'), 'O Senhor dos Anéis', 'J.R.R. Tolkien', 'Fantasia', 'ATIVO')
    RETURNING codigo INTO v_livro_aneis;

    INSERT INTO livro (codigo, titulo, autor, categoria, status)
    VALUES (nextval('livro_codigo_seq'), 'Dom Casmurro', 'Machado de Assis', 'Literatura Brasileira', 'ATIVO')
    RETURNING codigo INTO v_livro_casmurro;

    INSERT INTO livro (codigo, titulo, autor, categoria, status)
    VALUES (nextval('livro_codigo_seq'), 'Sapiens: Uma Breve História da Humanidade', 'Yuval Noah Harari', 'História', 'ATIVO')
    RETURNING codigo INTO v_livro_sapiens;

    -- =========================================================================
    -- Exemplares — O Senhor dos Anéis (3 exemplares)
    -- =========================================================================
    INSERT INTO exemplar (codigo, codigo_livro, status)
    VALUES (nextval('exemplar_codigo_seq'), v_livro_aneis, 'DISPONIVEL')
    RETURNING codigo INTO v_ex1;

    INSERT INTO exemplar (codigo, codigo_livro, status)
    VALUES (nextval('exemplar_codigo_seq'), v_livro_aneis, 'DISPONIVEL')
    RETURNING codigo INTO v_ex2;

    INSERT INTO exemplar (codigo, codigo_livro, status)
    VALUES (nextval('exemplar_codigo_seq'), v_livro_aneis, 'EMPRESTADO')
    RETURNING codigo INTO v_ex3;

    -- Exemplares — Dom Casmurro (2 exemplares)
    INSERT INTO exemplar (codigo, codigo_livro, status)
    VALUES (nextval('exemplar_codigo_seq'), v_livro_casmurro, 'DISPONIVEL')
    RETURNING codigo INTO v_ex4;

    INSERT INTO exemplar (codigo, codigo_livro, status)
    VALUES (nextval('exemplar_codigo_seq'), v_livro_casmurro, 'EMPRESTADO')
    RETURNING codigo INTO v_ex5;

    -- Exemplares — Sapiens (3 exemplares)
    INSERT INTO exemplar (codigo, codigo_livro, status)
    VALUES (nextval('exemplar_codigo_seq'), v_livro_sapiens, 'EMPRESTADO')
    RETURNING codigo INTO v_ex6;

    INSERT INTO exemplar (codigo, codigo_livro, status)
    VALUES (nextval('exemplar_codigo_seq'), v_livro_sapiens, 'DISPONIVEL')
    RETURNING codigo INTO v_ex7;

    INSERT INTO exemplar (codigo, codigo_livro, status)
    VALUES (nextval('exemplar_codigo_seq'), v_livro_sapiens, 'DISPONIVEL')
    RETURNING codigo INTO v_ex8;

    -- =========================================================================
    -- Empréstimos finalizados (devolvidos)
    -- =========================================================================

    -- Lucas pegou O Senhor dos Anéis #1 e devolveu
    INSERT INTO emprestimo (codigo, codigo_usuario, codigo_exemplar, data_emprestimo, data_devolucao, status)
    VALUES (nextval('emprestimo_codigo_seq'), v_u_lucas, v_ex1, '2026-05-01', '2026-05-14', 'FINALIZADO');

    -- Carla pegou Dom Casmurro #1 e devolveu
    INSERT INTO emprestimo (codigo, codigo_usuario, codigo_exemplar, data_emprestimo, data_devolucao, status)
    VALUES (nextval('emprestimo_codigo_seq'), v_u_carla, v_ex4, '2026-05-20', '2026-06-03', 'FINALIZADO');

    -- João Pedro pegou Sapiens #3 e devolveu
    INSERT INTO emprestimo (codigo, codigo_usuario, codigo_exemplar, data_emprestimo, data_devolucao, status)
    VALUES (nextval('emprestimo_codigo_seq'), v_u_joao, v_ex8, '2026-05-28', '2026-06-10', 'FINALIZADO');

    -- =========================================================================
    -- Empréstimos ativos (em andamento)
    -- Cada exemplar EMPRESTADO tem exatamente um empréstimo ATIVO.
    -- =========================================================================

    -- Maria Fernanda tem O Senhor dos Anéis #3
    INSERT INTO emprestimo (codigo, codigo_usuario, codigo_exemplar, data_emprestimo, data_devolucao, status)
    VALUES (nextval('emprestimo_codigo_seq'), v_u_maria, v_ex3, '2026-06-10', NULL, 'ATIVO');

    -- Ana Beatriz tem Dom Casmurro #2
    INSERT INTO emprestimo (codigo, codigo_usuario, codigo_exemplar, data_emprestimo, data_devolucao, status)
    VALUES (nextval('emprestimo_codigo_seq'), v_u_ana, v_ex5, '2026-06-15', NULL, 'ATIVO');

    -- Lucas tem Sapiens #1
    INSERT INTO emprestimo (codigo, codigo_usuario, codigo_exemplar, data_emprestimo, data_devolucao, status)
    VALUES (nextval('emprestimo_codigo_seq'), v_u_lucas, v_ex6, '2026-06-18', NULL, 'ATIVO');

END $$;
