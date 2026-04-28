package com.example;

import java.util.List;

public class Lion {

    boolean hasMane;

    private Predator predator;
    private Animal animal;

    public Lion(String sex, Feline feline) throws Exception {
        this.predator = feline;
        this.animal = feline;
        if ("Самец".equals(sex)) {
            hasMane = true;
        } else if ("Самка".equals(sex)) {
            hasMane = false;
        } else {
            throw new Exception("Используйте допустимые значения пола животного - самец или самка");
        }
    }

    public int getKittens() {
        return predator.getKittens();
    }

    public boolean doesHaveMane() {
        return hasMane;
    }

    public List<String> getFood() throws Exception {
        return animal.getFood("Хищник");
    }
}
