create database if not  exists bank_project;
use bank_project ;
create table account(
account_no int primary key auto_increment ,
name varchar(100) not null ,
balance decimal(12 , 2) not null default 0 check(balance >=0),
pin varchar(6) not null ,
status enum('active' , 'blocked') not null default 'active' ,
created_at timestamp default current_timestamp);
create table transaction_table(
 transaction_id int primary key auto_increment,
 account_no int not null ,
 foreign key ( account_no  ) references account(account_no )
 on delete cascade,
 transaction_type enum ('deposit' ,'withdraw', 'transfer' ) not null ,
 amount decimal(12 , 2) not null  check(amount>0),
 transaction_time timestamp default current_timestamp,
 reference_account int null ,
 foreign key (reference_account) references account(account_no)
 );
 alter table account 
 add constraint chck_pin_lngth check ( char_length(pin) between 4 and 6);
 create table login_attempts(
 account_no int not null ,
 foreign key ( account_no  ) references account(account_no )
 on delete cascade,
 attempts int not null default 0 ,
 last_attempt_time timestamp default current_timestamp 
 on update current_timestamp
 );
 alter table login_attempts
 modify column account_no int primary key;