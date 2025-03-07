CREATE TABLE Competicion (
    cod                 VARCHAR(20),
    nombre              VARCHAR(50),
    localizacion        VARCHAR(100),
    fechaInicio         DATE,
    fechaFin            DATE,
    tasaDeRegistro      DECIMAL(10),
    dniPromotor         VARCHAR(20),

    CONSTRAINT cp_competicion PRIMARY KEY (cod),
    CONSTRAINT calt_competicion FOREIGN KEY (dniPromotor)
        REFERENCES Promotor(dni),
    ON DELETE RESTRICT,
    ON UPDATE CASCADE
);