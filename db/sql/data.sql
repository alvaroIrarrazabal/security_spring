insert into customers(email,pwd) values
                                     ('account@gmail.com','irarrazabal'),
                                     ('cards@gmail.com','irarrazabal'),
                                     ('loans@gmail.com','irarrazabal'),
                                     ('balance@gmail.com','irarrazabal');

insert into roles(role_name,description) values
                                             ('ROLE_ADMIN','admin role'),
                                             ('ROLE_USER','user role');

insert into customer_roles(id_customer,role_name) values
                                                      (1,'ROLE_ADMIN'),
                                                      (2,'ROLE_ADMIN'),
                                                      (3,'ROLE_USER'),
                                                      (4,'ROLE_USER'); endpoint',4);