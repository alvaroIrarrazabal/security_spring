create table customers
(
    id    bigserial primary key,
    email varchar(50)  not null,
    pwd   varchar(500) not null
);

create table roles
(
    role_name   varchar(50) primary key,
    description varchar(100)
);

create table customer_roles
(
    id_customer bigint,
    role_name   varchar(50),

    constraint fk_customer
        foreign key (id_customer)
            references customers (id),

    constraint fk_role
        foreign key (role_name)
            references roles (role_name)
);


create table partners (
                          id bigserial primary key,
                          client_id varchar(256),
                          client_name varchar(256),
                          client_secret varchar(256),
                          scopes varchar(256),
                          grant_types varchar(256),
                          authentication_methods varchar(256),
                          redirect_uri varchar(256),
                          redirect_uri_logout varchar(256)
);