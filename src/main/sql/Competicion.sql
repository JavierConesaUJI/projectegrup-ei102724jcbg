CREATE TABLE Competicion (
    cod                 VARCHAR(20),
    nombre              VARCHAR(50),
    localizacion        VARCHAR(100),
    fechaInicio         DATE,
    fechaFin            DATE,
    tasaDeRegistro      NUMERIC(10,2),
    dniPromotor         VARCHAR(20),

    CONSTRAINT cp_competicion PRIMARY KEY (cod),
    CONSTRAINT calt_competicion FOREIGN KEY (dniPromotor)
            REFERENCES Promotor(dni)
            ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT chk_fechas_competicion CHECK (fechaFin > fechaInicio),
    CONSTRAINT chk_tasa_registro_no_negativa CHECK (tasaDeRegistro >= 0)
);
