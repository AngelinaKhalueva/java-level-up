package ru.development.patterns.badsamples.userrepo;

import java.util.Random;

public class User {

    private final int id;
    private final String name;

    public User(int id) {
        String[] names = {"Mary", "Frank"};
        int randomIndex = new Random().nextInt(names.length);

        this.id = id;
        this.name = names[randomIndex];
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
