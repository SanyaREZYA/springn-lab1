package org.srsoft.lab1;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.beans.PersistenceDelegate;

@Getter
@Setter
public class Person extends Entity {
    private String name;
    private int age;
    private Guitar guitar;

    public Person(Guitar guitar) {
        this.guitar = guitar;
    }

    public void playMusic() {
        System.out.println("Person " + name + " plays AC/DC");
        guitar.play();
    }
}
