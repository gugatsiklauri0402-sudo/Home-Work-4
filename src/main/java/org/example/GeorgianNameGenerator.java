package org.example;

import java.util.ArrayList;
import java.util.Random;

public class GeorgianNameGenerator {

    ArrayList<String> names = new ArrayList<>();

    public void names() {

        names.add("გუგა წიკლაური");
        names.add("სალომე უგუნურაშვილი");
        names.add("მარიამ ფიჩხაია");

    }

    public void getRandomName() {
        String name = names.get(new Random().nextInt(names.size()));
        System.out.println(name);
    }
}
