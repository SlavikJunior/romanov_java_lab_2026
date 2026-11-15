create table if not exists course (
    id bigserial primary key,
    title varchar(200) not null,
    description varchar(500),
    price numeric(10, 2) not null
);
