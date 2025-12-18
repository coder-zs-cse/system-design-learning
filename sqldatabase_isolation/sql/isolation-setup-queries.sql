select database isolation_levels;

-- check transaction isolation in mysql and psql
show transaction_isolation;
select @@transaction_isolation;
-- read commited
-- repeatable  reads
-- serializable
-- read uncommitted

-- set transaction isolation
set session transaction isolation level read uncommitted;

-- set autocommit false in mysql and psql
set autocommit=0;
begin;

-- set statement timeout
set statement_timeout='10s'; -- bad query, large data, etc
set lock_timeout='300ms'; -- locked back other txn, rollback and retry later


-- diff between psql and mysql -> mysql allows dirty


create table users (
   id int primary key ,
   name varchar(50)
);

insert into users (id, name) values (1,'zubin');

update users set id=2 where name='zubin';

select * from users;

update users set id=4 where name='zubin';

-- isolation_levels=!# means transaction failed. will be rolledback
-- isolation_levels=*# means we are inside a transaction



