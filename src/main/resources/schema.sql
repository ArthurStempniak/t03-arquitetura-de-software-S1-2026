CREATE TABLE produtos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    preco DECIMAL(19, 2) NOT NULL,
    is_premium BOOLEAN NOT NULL,
    quantidade_estoque INT NOT NULL
);