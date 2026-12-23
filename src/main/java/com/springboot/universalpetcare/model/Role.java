package com.springboot.universalpetcare.model;

import org.hibernate.annotations.NaturalId;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NaturalId
    private String name;

    public Role(String name) {
        this.name = name;
    }

    public String getName() {
        return name != null ? name : "";
    }
}
