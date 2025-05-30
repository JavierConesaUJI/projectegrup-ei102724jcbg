CREATE TABLE Carrera (
    cod              VARCHAR(20),
    distancia        NUMERIC(6,2),
    altitud          NUMERIC(6,2),
    inicio           VARCHAR(100),
    fin              VARCHAR(100),
    categoria        VARCHAR(50),
    codCompeticion   VARCHAR(20),
    precio           NUMERIC(6,2),

    CONSTRAINT cp_carrera PRIMARY KEY (cod),
    CONSTRAINT calt_carrera FOREIGN KEY(codCompeticion)
            REFERENCES Competicion(cod)
            ON DELETE RESTRICT ON UPDATE CASCADE
);