create table if not exists study_plan (
    student_email varchar(100) not null,
    course_id bigint not null,
    course_title varchar(200) not null,
    course_description varchar(500),
    course_price double precision not null,
    added_at date not null,
    primary key (student_email, course_id)
);
