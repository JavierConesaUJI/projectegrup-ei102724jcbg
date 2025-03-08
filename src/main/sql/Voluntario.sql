CREATE TABLE Voluntario (
    dni             VARCHAR(20),
    nombre          VARCHAR(20),
    apellido        VARCHAR(20),
    email           VARCHAR(50),
    disponibilidad  VARCHAR(100),

    CONSTRAINT cp_voluntario PRIMARY KEY (dni)
);
