package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


import javax.persistence.*;
import java.util.Objects;

@Getter
@Setter
@ToString
@Entity
@Table(name = "roles")
public class Roles {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String id;
    private String name;
    private String description;
    private String status;
    private String roleType;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Roles roles = (Roles) o;
        return Objects.equals(id, roles.id) &&
                Objects.equals(name, roles.name) &&
                Objects.equals(roleType, roles.roleType) &&
                Objects.equals(description, roles.description) &&
                Objects.equals(status, roles.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, roleType, description, status);
    }

}
