package com.irarrazabal.app_security.entites;


import jakarta.persistence.*;
import lombok.Data;

import java.math.BigInteger;

@Entity
@Table(name="roles")
@Data
public class RoleEntity {

    @Id
    @Column(name="role_name")
    private String name;
    private String description;

}
