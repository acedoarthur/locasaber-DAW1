-- Papéis do sistema
INSERT INTO papel (codigo, nome) VALUES (nextval('papel_codigo_seq'), 'ROLE_ADMIN');
INSERT INTO papel (codigo, nome) VALUES (nextval('papel_codigo_seq'), 'ROLE_OPERADOR');

-- Usuário administrador padrão (senha: admin123 — criptografar via BCrypt na aplicação)
-- {bcrypt} da senha "admin123"
INSERT INTO usuario (codigo, nome, email, senha, nome_usuario, ativo)
VALUES (nextval('usuario_codigo_seq'), 'Administrador', 'admin@locasaber.com',
        '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
        'admin', TRUE);

-- Vincula admin ao papel ROLE_ADMIN (codigo 1)
INSERT INTO usuario_papel (codigo_usuario, codigo_papel)
VALUES (1, 1);
