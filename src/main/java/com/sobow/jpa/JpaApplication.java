package com.sobow.jpa;

import com.github.javafaker.Faker;
import com.sobow.jpa.models.Author;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JpaApplication implements CommandLineRunner {
    
    private final AuthorRepository authorRepository;
    private final VideoRepository videoRepository;
    
    public JpaApplication(AuthorRepository authorRepository, VideoRepository videoRepository) {
        this.authorRepository = authorRepository;
        this.videoRepository = videoRepository;
    }
    
    public static void main(String[] args) {
        SpringApplication.run(JpaApplication.class, args);
    }
    
    @Transactional // Tworzy kontekst transakcji i utrzymuje sesję Hibernate’a otwartą na czas działania metody.
    @Override
    public void run(String... args) throws Exception {
        Faker faker = new Faker();
        for (int i = 0; i < 50; i++) {
            var author = Author.builder()
                               .firstName(faker.name().firstName())
                               .lastName(faker.name().lastName())
                               .age(faker.number().numberBetween(10,50))
                               .email(faker.internet().emailAddress())
                               .build();
            
            authorRepository.save(author);
        }
        
        authorRepository.findAllByAgeGreaterOrEqualThan(40).forEach(System.out::println);
    }
}
