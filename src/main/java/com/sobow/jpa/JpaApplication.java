package com.sobow.jpa;

import com.sobow.jpa.models.Author;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JpaApplication implements CommandLineRunner {
    
    private final AuthorRepository repository;
    
    public JpaApplication(AuthorRepository repository) {
        this.repository = repository;
    }
    
    public static void main(String[] args) {
        SpringApplication.run(JpaApplication.class, args);
    }
    
    @Override
    public void run(String... args) throws Exception {
        var author = Author.builder()
              .firstName("Patryk")
              .lastName("Tak")
              .age(29)
              .email("address@email.com")
              .build();
        
        repository.save(author);
        
    }
}
