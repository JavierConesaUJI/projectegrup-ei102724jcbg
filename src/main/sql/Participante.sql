CREATE TABLE Participante (
    dni             VARCHAR(20),
    nombre          VARCHAR(20),
    apellido        VARCHAR(20),
    sexo            VARCHAR(20),
    fechaNacimiento DATE,
    email           VARCHAR(100),
    metodoDePago    VARCHAR(50),
    clubcif         VARCHAR(20),

    CONSTRAINT cp_participante PRIMARY KEY (dni),
    CONSTRAINT fk_club FOREIGN KEY (clubcif)
            REFERENCES club(cif)
            ON DELETE SET NULL ON UPDATE CASCADE,
    CONSTRAINT chk_fecha_nacimiento_valida CHECK (fechaNacimiento <= CURRENT_DATE AND fechaNacimiento > '1900-01-01'),
    CONSTRAINT chk_sexo_valido CHECK (sexo IN ('Masculino','Femenino'))

);