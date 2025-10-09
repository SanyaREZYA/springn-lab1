package org.srsoft.lab1;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Guitar {
    private String title;
    private String sound;

    public void play() {
        System.out.println(sound);
    }
}
