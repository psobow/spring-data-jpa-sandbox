package com.sobow.jpa.models;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = false)
@Data
@NoArgsConstructor
@Entity
@SuperBuilder
public class Course extends BaseEntity {
    
    
    private String name;
    
    private String description;
    
    @ManyToMany
    @JoinTable(name = "authors_courses", joinColumns = @JoinColumn(name = "course_id"), inverseJoinColumns = @JoinColumn(name = "author_id"))
    private List<Author> authors;
    
    @OneToMany(mappedBy = "course", fetch = FetchType.LAZY)
    private List<Section> sections;
}
