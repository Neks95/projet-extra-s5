CREATE DATABASE patient_extra;
use patient_extra;

CREATE TABLE groupe_sanguin(
	id_groupe_sanguin INT PRIMARY KEY AUTO_INCREMENT,
	libelle VARCHAR(10)
);


CREATE TABLE patient(
	id_patient INT PRIMARY KEY AUTO_INCREMENT,
	nom VARCHAR(100),
	prenom VARCHAR(100),
	date_naissance DATE,
	sexe VARCHAR(1),
	telephone VARCHAR(20),
	email VARCHAR(25),
	adresse TEXT,
	hasQrcode BOOLEAN,
	id_groupe_sanguin INT,
	qrcode_url TEXT,
	FOREIGN KEY (id_groupe_sanguin) REFERENCES groupe_sanguin(id_groupe_sanguin)
);



USE patient_extra;

INSERT INTO groupe_sanguin (libelle) VALUES
                                         ('A+'), ('A-'), ('B+'), ('B-'), ('AB+'), ('AB-'), ('O+'), ('O-');

INSERT INTO patient (nom, prenom, date_naissance, sexe, telephone, email, adresse, hasQrcode, id_groupe_sanguin, qrcode_url) VALUES
                                                                                                                                 ('RAKOTOMANGA', 'Nekena',  '2004-03-12', 'M', '034 12 345 67', 'nekena@mail.mg',      'Lot II A 45 Antananarivo',   FALSE, 1, NULL),
                                                                                                                                 ('RANDRIANA',   'Fanja',   '1998-07-25', 'F', '032 98 765 43', 'fanja.r@mail.mg',     'Lot IVG 12 Ambohimanarina',  FALSE, 7, NULL),
                                                                                                                                 ('RAKOTO',      'Jean',    '1985-11-02', 'M', '033 45 678 90', 'jean.rakoto@mail.mg', 'Andoharanofotsy',            FALSE, 3, NULL),
                                                                                                                                 ('RASOANAIVO',  'Voahangy','1992-01-18', 'F', '034 55 222 11', 'voahangy@mail.mg',    'Ivandry Antananarivo',       FALSE, 5, NULL),
                                                                                                                                 ('ANDRIAMIHAJA','Hery',    '1976-09-30', 'M', '032 11 000 99', 'hery.a@mail.mg',      'Analakely Antananarivo',     FALSE, 8, NULL),
                                                                                                                                 ('RAZAFY',      'Miora',   '2001-05-07', 'F', '033 77 888 22', 'miora.razafy@mail.mg','Ankadifotsy Antananarivo',    FALSE, 2, NULL);
