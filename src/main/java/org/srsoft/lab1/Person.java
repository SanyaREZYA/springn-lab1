package org.srsoft.lab1;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Getter
@Setter
public class Person extends Entity {

    @Value("${person.name:Default Name}")
    private String name;

    @Value("${person.age:18}")
    private int age;

    private final Guitar guitar;

    @Autowired
    public Person(Guitar guitar) {
        this.guitar = guitar;
    }

    public void playMusic() {
        System.out.println("Person " + name + " plays AC/DC");
        guitar.play();
    }

    @PostConstruct
    public void init() {
        System.out.println("Person is initialized with name " + name);
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Person is terminated");
    }
}
