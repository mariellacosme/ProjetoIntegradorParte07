DROP DATABASE IF EXISTS ProjetoIntegrador02BD;
CREATE DATABASE ProjetoIntegrador02BD;
USE ProjetoIntegrador02BD;

CREATE TABLE paciente (
    idpaciente INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    cpf VARCHAR(11) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL,
    telefone VARCHAR(15) NOT NULL,
    endereco TEXT NOT NULL,
    planodesaude VARCHAR(255)
);

CREATE TABLE medico (
    idmedico INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    cpf VARCHAR(11) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL,
    telefone VARCHAR(15) NOT NULL,
    endereco TEXT NOT NULL,
    crm VARCHAR(15) NOT NULL UNIQUE,
    especialidade VARCHAR(255) NOT NULL,
    diasdisponiveis VARCHAR(255),
    horariosdisponiveis TEXT
);

CREATE TABLE consulta (
    idconsulta INT AUTO_INCREMENT PRIMARY KEY,
    paciente_id INT NOT NULL,
    medico_id INT NOT NULL,
    data DATE NOT NULL,
    hora TIME NOT NULL,
	status ENUM('pendente', 'realizada', 'cancelada') DEFAULT 'pendente',
    FOREIGN KEY (paciente_id) REFERENCES paciente(idpaciente),
    FOREIGN KEY (medico_id) REFERENCES medico(idmedico)
);

CREATE TABLE informacoesmedicas (
    idinformacoesmedicas INT AUTO_INCREMENT PRIMARY KEY,
    paciente_id INT NOT NULL,
    medico_id INT NOT NULL,
    descricao TEXT NOT NULL,
    dataregistro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (paciente_id) REFERENCES paciente(idpaciente),
    FOREIGN KEY (medico_id) REFERENCES medico(idmedico)
);

CREATE TABLE relatorio (
    idrelatorio INT AUTO_INCREMENT PRIMARY KEY,
    consulta_id INT NOT NULL,
    tipo ENUM('realizada', 'pendente', 'cancelada') NOT NULL,
    datainicio DATE NOT NULL,
    datafim DATE NOT NULL,
    resumodeconsultas TEXT,
    FOREIGN KEY (consulta_id) REFERENCES consulta(idconsulta)
);
