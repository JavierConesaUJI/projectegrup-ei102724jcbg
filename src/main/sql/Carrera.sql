CREATE TABLE Carrera (
    cod              VARCHAR(20),
    distancia        FLOAT,
    altitud          FLOAT,
    inicio           VARCHAR(100),
    fin              VARCHAR(100),
    categoria        VARCHAR(50),
    codCompeticion   VARCHAR(20),

    CONSTRAINT cp_carrera PRIMARY KEY (cod),
    CONSTRAINT calt_carrera FOREIGN KEY(codCompeticion)
            REFERENCES Competicion(cod)
            ON DELETE RESTRICT ON UPDATE CASCADE
);