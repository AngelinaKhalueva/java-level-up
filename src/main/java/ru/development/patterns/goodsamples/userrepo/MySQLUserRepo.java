package ru.development.patterns.goodsamples.userrepo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Конкретная реализация
public class MySQLUserRepo implements UserRepository {

    private static final Logger logger = LoggerFactory.getLogger(MySQLUserRepo.class);

    @Override
    public User getUser(int userId) {
        logger.info("MySql: запрос пользователя {}", userId);
        return new User(userId);
    }
}
