package com.sobow.jpa;

import com.sobow.jpa.models.Author;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Integer>, JpaSpecificationExecutor<Author> {

    // SELECT * FROM author WHERE first_name = ?
    List<Author> findAllByFirstName(String firstName);
    
    List<Author> findAllByFirstNameIgnoreCase(String firstName);
    
    // SELECT * FROM author WHERE first_name like '%patr%'
    List<Author> findAllByFirstNameContainingIgnoreCase(String partOfName);
    
    // SELECT * FROM author WHERE first_name like 'patr%'
    List<Author> findAllByFirstNameStartsWithIgnoreCase(String partOfName);
    
    // SELECT * FROM author WHERE first_name like '%yk'
    List<Author> findAllByFirstNameEndsWithIgnoreCase(String partOfName);
    
    // SELECT * FROM author WHERE first_name in ('ali', 'bou', 'coding')
    List<Author> findAllByFirstNameInIgnoreCase(List<String> firstNames);
    
    // JPQL to język zapytań przypominający SQL, ale operujący na obiektach Javy i nazwach pól z encji, a nie na tabelach i kolumnach z bazy danych.
    @Transactional
    @Modifying
    @Query("UPDATE Author a SET a.age = :age WHERE a.id = :id")
    int updateAuthorAge(int age, int id);

    List<Author> findAllByAgeGreaterOrEqualThan(@Param("age") int age);
}
