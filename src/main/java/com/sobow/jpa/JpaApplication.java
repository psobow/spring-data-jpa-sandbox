package com.sobow.jpa;

import com.sobow.jpa.models.Author;
import com.sobow.jpa.models.Video;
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
    
    @Override
    public void run(String... args) throws Exception {
        var author = Author.builder()
                           .firstName("Patryk")
                           .lastName("Tak")
                           .age(29)
                           .email("address@email.com")
                           .build();
        
        authorRepository.save(author);
        
        var video = Video.builder()
                         .name("abc")
                         .videoLength(5)
                         .build();
        
        videoRepository.save(video);
    }
}
