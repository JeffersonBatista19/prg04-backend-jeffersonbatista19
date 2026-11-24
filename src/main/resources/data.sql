-- data.sql — Dados iniciais para o banco H2
-- Este arquivo é executado automaticamente ao subir a aplicação
-- Permite testar a API no Postman sem precisar cadastrar antes

INSERT INTO usuarios (nome, email, senha, status) VALUES
  ('Ana Souza',    'ana.souza@email.com',    'senha123', 'Ativo'),
  ('Bruno Lima',   'bruno.lima@email.com',   'senha123', 'Ativo'),
  ('Carla Dias',   'carla.dias@email.com',   'senha123', 'Inativo'),
  ('Diego Alves',  'diego.alves@email.com',  'senha123', 'Ativo'),
  ('Elaine Rocha', 'elaine.rocha@email.com', 'senha123', 'Pendente');
