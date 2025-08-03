package com.sobow.jpa.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.NamedQuery;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = false)
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Entity
@NamedQuery(
    name = "Author.findAllByAgeGreaterOrEqualThan",
    query = "SELECT a FROM Author a WHERE a.age >= :age"
)
// we have lazy loading on courses, so we may encounter LazyInitializationException
// we can create JPQL with LEFT JOIN FETCH like this in Repository
// @Query("SELECT a FROM Author a LEFT JOIN FETCH a.courses WHERE a.age >= :age")
// List<Author> findAllByAgeGreaterOrEqualThan(int age);

public class Author extends BaseEntity {
    
    /*
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "author_seq")
    @SequenceGenerator(name = "author_seq", sequenceName = "author_seq", allocationSize = 50)
    private Integer id;
     */
    
    
    @Column(name = "first_name", length = 50)
    private String firstName;
    
    private String lastName;
    
    private String email;
    
    private int age;
    
    // relation
    @ManyToMany(mappedBy = "authors", fetch = FetchType.EAGER)
    private List<Course> courses;
    

}
