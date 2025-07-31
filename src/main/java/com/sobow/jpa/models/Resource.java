package com.sobow.jpa.models;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = false)
@Data
@NoArgsConstructor
@Entity
public class Resource extends BaseEntity {
    

    private String name;
    
    private int size;
    
    private String url;
    
}
