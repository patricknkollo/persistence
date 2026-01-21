CREATE TABLE Personne (
                   personid SERIAL,
                   prenom varchar(255),
                   nom varchar(255),
                   email varchar(255),
                   street varchar(255),
                   stadt varchar(255),
                   plz varchar(255),
                   land varchar(255),
                   geb DATE,
                   PRIMARY KEY (personid)
               );