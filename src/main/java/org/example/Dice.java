package org.example;

import java.util.Random;

public class Dice {
    private final int faces;
    private final Random random = new Random();

    public Dice(int faces){
        this.faces=faces;
    }

    public int roll(){
        return random.nextInt(faces)+1;
    }
}
