create table app_user
(
    id       bigserial primary key,
    email    varchar(200) unique not null,
    password varchar(200)        not null,
    role     varchar(30)         not null
);

create table category
(
    id   bigserial primary key,
    name varchar(120) not null
);

create table product
(
    id          bigserial primary key,
    name        varchar(180)   not null,
    price       numeric(12, 2) not null,
    category_id bigint references category (id)
);
