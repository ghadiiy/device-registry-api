 create table devices(
       device_id varchar(15) primary key,
       device_name varchar(75) not null,
       device_type enum('RFID','IO','CAMERA') NOT NULL
 );