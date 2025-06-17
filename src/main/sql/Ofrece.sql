CREATE TABLE Ofrece (
    codCompeticion  VARCHAR(20),
    dniVoluntario   VARCHAR(20),

    CONSTRAINT cp_ofrece PRIMARY KEY (codCompeticion, dniVoluntario),
    CONSTRAINT calt_ofrece_competicion FOREIGN KEY (codCompeticion)
            REFERENCES Competicion(cod)
            ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT calt_ofrece_voluntario FOREIGN KEY (dniVoluntario)
            REFERENCES Voluntario(dni)
            ON DELETE RESTRICT ON UPDATE CASCADE
);