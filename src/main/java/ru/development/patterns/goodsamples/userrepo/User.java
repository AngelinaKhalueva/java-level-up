package ru.development.patterns.goodsamples.userrepo;

import java.util.Random;

public class User {

    private final int userId;
    private final String name;

    public User(int userId) {
        String[] names = {"Alice", "Bob"};
        int randomIndex = new Random().nextInt(names.length);

        this.userId = userId;
        this.name = names[randomIndex];
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }
}
