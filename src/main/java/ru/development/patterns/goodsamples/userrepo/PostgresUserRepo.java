package ru.development.patterns.goodsamples.userrepo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Конкретная реализация
public class PostgresUserRepo implements UserRepository {

    private static final Logger logger = LoggerFactory.getLogger(PostgresUserRepo.class);

    @Override
    public User getUser(int userId) {
        logger.info("Postgres: запрос пользователя {}", userId);
        return new User(userId);
    }
}
