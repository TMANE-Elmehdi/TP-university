create database DB_academy;
use DB_academy;

create table colleges(
	id_college int primary key auto_increment,
    site char(255)
);

create table departements(
	id_departement int primary key auto_increment,
    nom char ,
    id_college int,
    foreign key (id_college) references colleges (id_college)
); 
describe departements;

create table salles(
	id_salle int primary key auto_increment,
    nb_places int
);

create table matieres(
	id_matiere int primary key auto_increment,
    nom char(255),
    id_salle int,
    foreign key (id_salle) references salles (id_salle)
);

create table enseignants(
	id_enseignant int primary key auto_increment,
    nom char(255),
    prenom char(255),
    tel char(255),
    email char(255) unique,
    date_recrutement date,
    indice char(255),
    id_matiere int,
    id_departement int,
    foreign key (id_matiere) references matieres (id_matiere),
    foreign key (id_departement) references departements (id_departement)
);

create table etudiants(
	id_etudiant int primary key auto_increment,
    nom char(255),
    prenom char(255),
    tel char(255),
    email char(255) unique,
    annee_inscr date
);

create table etudiant_matiere(
	id_etudiant int,
    id_matiere int,
    note float,
    primary key (id_etudiant,id_matiere),
    foreign key (id_etudiant) references etudiants (id_etudiant),
    foreign key (id_matiere) references matieres (id_matiere)
    );
    
    
    
insert into colleges value (null,'ColSite.com');
insert into salles values (null,25),(null,29),(null,30);

insert into etudiants values (null,'tmane','elmehdi','0700000001','m@gmail.com','2026-09-27'),
(null,'test2','test22','0700000002','t2@gmail.com','2026-09-27'),
(null,'tets3','test33','0700000003','t3@gmail.com','2026-09-27');


insert into matieres values (null,'BD',1),(null,'algo',2),(null,'java',3);


insert into etudiant_matiere values (1,1,20),(1,2,20),(1,3,20),
									(2,1,20),(2,2,20),(2,3,20),
									(3,1,20),(3,2,20),(3,3,20);

insert into departements values(null,'info',1);


insert into enseignants values(null,'prof1','prof11','0600000001','p1@gmail.com','2026-09-01','p1',1,1),
							  (null,'prof2','prof22','0600000002','p2@gmail.com','2026-09-01','p2',2,1),
                              (null,'prof3','prof33','0600000003','p3@gmail.com','2026-09-01','p3',3,1);

