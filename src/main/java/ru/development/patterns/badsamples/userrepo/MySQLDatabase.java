package ru.development.patterns.badsamples.userrepo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MySQLDatabase {

    private static final Logger logger = LoggerFactory.getLogger(MySQLDatabase.class);

    public User getUser(int userId) {
        logger.info("SELECT * FROM users WHERE id = {}", userId);
        return new User(userId);
    }
}
