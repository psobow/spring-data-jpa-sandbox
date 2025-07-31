package com.sobow.jpa.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;


@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
/*
In this strategy default pkey in child class will be also a fkey to resource entity
 */
public class Resource {
    
    @Id
    @GeneratedValue
    private Integer id;
    
    private String name;
    
    private int size;
    
    private String url;
    
}
