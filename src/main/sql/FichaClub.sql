CREATE TABLE FichaClub (
    id              VARCHAR(20),
    validezFecha    DATE,
    dniParticipante VARCHAR(20),
    cifClub         VARCHAR(20),

    CONSTRAINT calt_fichaclub_participante FOREIGN KEY (dniParticipante)
            REFERENCES Participante(dni)
            ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT calt_fichaclub_club  FOREIGN KEY (cifClub)
            REFERENCES Club(cif)
            ON DELETE RESTRICT ON UPDATE CASCADE
);