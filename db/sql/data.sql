insert into customers(email,pwd) values
                                     ('account@debuggeandoideas.com','$2a$10$8apHW6rpxH.jIhDI0PSOeeoEA4dHTpcEhae2cZ0C6J/BVWmO3vQei'),
                                     ('cards@debuggeandoideas.com','$2a$10$8apHW6rpxH.jIhDI0PSOeeoEA4dHTpcEhae2cZ0C6J/BVWmO3vQei'),
                                     ('loans@debuggeandoideas.com','$2a$10$8apHW6rpxH.jIhDI0PSOeeoEA4dHTpcEhae2cZ0C6J/BVWmO3vQei'),
                                     ('balance@debuggeandoideas.com','$2a$10$8apHW6rpxH.jIhDI0PSOeeoEA4dHTpcEhae2cZ0C6J/BVWmO3vQei');

insert into roles(role_name,description) values
                                             ('ROLE_ADMIN','admin role'),
                                             ('ROLE_USER','user role');

insert into customer_roles(id_customer,role_name) values
                                                      (1,'ROLE_ADMIN'),
                                                      (2,'ROLE_ADMIN'),
                                                      (3,'ROLE_USER'),
                                                      (4,'ROLE_USER');




insert into partners(
    client_id,
    client_name,
    client_secret,
    scopes,
    grant_types,
    authentication_methods,
    redirect_uri,
    redirect_uri_logout
)
values ('debuggeandoideas',
            'debuggeando ideas',
            '$2a$10$lyzhVKajz6gqwmGfNqWKjeA3lwHq5kgoCCqh9bQfNrLc/au0YeaT6',
            'read,write',
            'authorization_code,refresh_token',
            'client_secret_basic,client_secret_jwt',
            'https://oauthdebugger.com/debug',
            'https://springone.io/authorized')
