package com.sobow.jpa.models.Specification;

import com.sobow.jpa.models.Author;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;

public class AuthorSpec {
    
    public static Specification<Author> hasAge(int age) {
        return (root, query, builder) -> {
            if (age < 0) return null;
            root.fetch("courses", JoinType.LEFT);
            query.distinct(true);
            return builder.equal(root.get("age"), age);
        };
    }
    
    
    public static Specification<Author> firstNameLike(String firstName) {
        return (root, query, builder) -> {
            if (firstName == null) return null;
            root.fetch("courses", JoinType.LEFT);
            query.distinct(true);
            return builder.like(root.get("firstName"), "%" + firstName + "%");
        };
    }
    
    
}
