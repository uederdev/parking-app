create table usuarios (
    id uuid not null primary key,
    username varchar(255) not null unique,
    password varchar(255) not null,
    role varchar(100) not null,
    created_at timestamp not null default now(),
    update_at timestamp not null default now(),
    created_user uuid,
    updated_user uuid
);
