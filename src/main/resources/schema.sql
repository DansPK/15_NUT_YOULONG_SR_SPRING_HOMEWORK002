CREATE DATABASE schooldb;


create table if not exists students(
    student_id SERIAL PRIMARY KEY,
    student_name varchar(255) NOT NULL,
    email varchar(255) NOT NULL  ,
    phone_number varchar(14)
);

create table if not exists  instructors(
    instructor_id SERIAL PRIMARY KEY ,
    instructor_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) not null
);

create table if not exists  courses(
  course_id SERIAL PRIMARY KEY ,
  course_name VARCHAR(255) NOT NULL ,
  description text not null,
  instructor_id INTEGER not null,
  CONSTRAINT fk_instructor foreign key (instructor_id) references instructors(instructor_id) ON DELETE CASCADE ON UPDATE CASCADE
);

create table if not exists student_course(
  student_id int,
  course_id int,
  CONSTRAINT fk_student foreign key (student_id) references students(student_id) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT fk_course foreign key (course_id) references courses(course_id) ON DELETE CASCADE ON UPDATE CASCADE

);

TRUNCATE table students cascade ;

ALTER TABLE students alter column phone_number type varchar(14);