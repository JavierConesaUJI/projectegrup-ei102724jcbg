CREATE TABLE Participante (
    dni             VARCHAR(20),
    nombre          VARCHAR(20),
    apellido        VARCHAR(20),
    categoria       VARCHAR(50),
    fechaNacimiento DATE,
    email           VARCHAR(100),
    metodoDePago    VARCHAR(50),

    CONSTRAINT cp_participante PRIMARY KEY (dni)
);