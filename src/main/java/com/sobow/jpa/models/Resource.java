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
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
/*
In this strategy every entity will have its own table with all attributes from supper class

- When we want to querry the base class resource select * from resource, but we have one issue in the background when
we querry the base class it will also return all the subclass records by using a union statement. it happens no matter
which strategy we use.

- we can no longer use identity key generation method

 */
public class Resource {
    
    @Id
    @GeneratedValue
    private Integer id;
    
    private String name;
    
    private int size;
    
    private String url;
    
}
