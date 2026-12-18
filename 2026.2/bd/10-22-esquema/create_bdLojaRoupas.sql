CREATE DATABASE bdLojaRoupas;

USE bdLojaRoupas;

CREATE TABLE
    tbFabricante (
        codFabricante INT PRIMARY KEY,
        nomeFabricante VARCHAR(100)
    );

CREATE TABLE
    tbFuncionario (
        codFuncionario INT PRIMARY KEY,
        nomeFuncionario VARCHAR(100),
        idadeFuncionario INT,
        dataAdmissao DATE,
        salarioFuncionario DECIMAL(10, 2)
    );

CREATE TABLE
    tbVendedor (
        codVendedor INT PRIMARY KEY,
        nomeVendedor VARCHAR(100)
    );

CREATE TABLE
    tbCliente (
        codCliente INT PRIMARY KEY,
        nomeCliente VARCHAR(100),
        idadeCliente INT
    );

CREATE TABLE
    tbProduto (
        codProduto INT PRIMARY KEY,
        nomeProduto VARCHAR(100),
        precoProduto DECIMAL(10, 2),
        dataEntradaProduto DATE,
        estoqueProduto INT,
        codFuncionario INT,
        codFabricante INT,
        FOREIGN KEY (codFuncionario) REFERENCES tbFuncionario (codFuncionario),
        FOREIGN KEY (codFabricante) REFERENCES tbFabricante (codFabricante)
    );

CREATE TABLE
    tbVenda (
        codVenda INT PRIMARY KEY,
        dataVenda DATE,
        codCliente INT,
        codVendedor INT,
        totalVenda DECIMAL(10, 2),
        FOREIGN KEY (codCliente) REFERENCES tbCliente (codCliente),
        FOREIGN KEY (codVendedor) REFERENCES tbVendedor (codVendedor)
    );

CREATE TABLE
    tbItensVenda (
        codItensVenda INT PRIMARY KEY,
        codVenda INT,
        codProduto INT,
        quantidadeItens INT,
        subTotalItens DECIMAL(10, 2),
        FOREIGN KEY (codVenda) REFERENCES tbVenda (codVenda),
        FOREIGN KEY (codProduto) REFERENCES tbProduto (codProduto)
    );