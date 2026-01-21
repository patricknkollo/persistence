CREATE TABLE Datei (
    id SERIAL,
    name varchar(255),
    typ varchar(255),
    beschreibung varchar(255),
    fachVom DATE,
    fachBis DATE,
    erstellt DATE,
    daten varchar(255),
    groesse INTEGER,
    techVom DATE,
    techBis DATE
);
