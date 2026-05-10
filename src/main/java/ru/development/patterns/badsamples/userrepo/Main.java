package ru.development.patterns.badsamples.userrepo;

import ru.development.patterns.goodsamples.userrepo.MySQLUserRepo;

public class Main {

    public static void main(String[] args) {
        UserReport repo = new UserReport();
        repo.generate(1);
    }
}
