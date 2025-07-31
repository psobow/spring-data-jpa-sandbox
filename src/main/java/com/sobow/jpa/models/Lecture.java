package com.sobow.jpa.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = false)
@Data
@NoArgsConstructor
@Entity
public class Lecture extends BaseEntity {
    
    
    private String name;
    
    @ManyToOne
    @JoinColumn(name = "section_id")
    private Section section;
    
    @OneToOne
    @JoinColumn(name = "resource_id")
    private Resource resource;
    
}
