create database pcUno;
use pcUno;

Create table usuarios (
	id int,
    usuario varchar (100),
    passw varchar (25)
); 

insert into usuarios (id, usuario, passw) values (1, 'Alessona', '020226');

select * from usuarios;
