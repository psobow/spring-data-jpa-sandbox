package com.sobow.jpa;

import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JpaApplication implements CommandLineRunner {
    
    private final AuthorRepository authorRepository;
    private final VideoRepository videoRepository;
    private final SectionRepository sectionRepository;
    private final CourseRepository courseRepository;
    
    public JpaApplication(AuthorRepository authorRepository,
                          VideoRepository videoRepository,
                          SectionRepository sectionRepository,
                          CourseRepository courseRepository) {
        this.authorRepository = authorRepository;
        this.videoRepository = videoRepository;
        this.sectionRepository = sectionRepository;
        this.courseRepository = courseRepository;
    }
    
    public static void main(String[] args) {
        SpringApplication.run(JpaApplication.class, args);
    }
    
    @Transactional // Tworzy kontekst transakcji i utrzymuje sesję Hibernate’a otwartą na czas działania metody.
    @Override
    public void run(String... args) throws Exception {
        
        /*
        Faker faker = new Faker();
        var author = Author.builder()
                           .firstName(faker.name().firstName())
                           .lastName(faker.name().lastName())
                           .age(faker.number().numberBetween(10,50))
                           .email(faker.internet().emailAddress())
                           .build();
        */
        
        
        /*
        Section section1 = Section.builder()
                                  .name("My Section 1")
                                  .build();
        Section section2 = Section.builder()
                                  .name("My Section 2")
                                  .build();
        
        Course course = Course.builder()
                              .description("My course")
                              .sections(new ArrayList<>(List.of(section1, section2)))
                              .authors(new ArrayList<>())
                              .build();
        section1.setCourse(course);
        section2.setCourse(course);
        
        var author = Author.builder()
                           .firstName("Patryk")
                           .lastName("Tak")
                           .age(20)
                           .email("address@email.com")
                           .courses(new ArrayList<>(List.of(course)))
                           .build();
        course.getAuthors()
              .add(author);
        
        sectionRepository.saveAll(List.of(section1, section2));
        courseRepository.save(course);
        authorRepository.save(author);
        */
        // authorRepository.findAllByAgeGreaterOrEqualThan(40).forEach(System.out::println);
        
        //Specification<Author> spec = AuthorSpec.hasAge(25)
        // .or(AuthorSpec.firstNameLike("Nick"));
        
        System.out.println("A");
        System.out.println("A");
        System.out.println("A");
        System.out.println("A");
        System.out.println("A");
        
        authorRepository.findById(1).get().getCourses().get(0);
    }
}
