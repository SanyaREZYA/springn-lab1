package org.srsoft.lab1;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Guitar {

    @Value("${guitar.title:Default Guitar}")
    private String title;

    @Value("${guitar.sound:Strum Strum}")
    private String sound;

    public void play() {
        System.out.println(sound);
    }

    @PostConstruct
    public void init() {
        System.out.println("Guitar is initialized with title " + title);
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Guitar is terminated");
    }
}
