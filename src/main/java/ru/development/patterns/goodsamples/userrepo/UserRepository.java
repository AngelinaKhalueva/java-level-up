package ru.development.patterns.goodsamples.userrepo;

// Абстракция
public interface UserRepository {

    User getUser(int userId);
}
