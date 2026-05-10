package ru.development.patterns.badsamples.userrepo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UserReport {

    private static final Logger logger = LoggerFactory.getLogger(UserReport.class);
    private final MySQLDatabase database = new MySQLDatabase(); // Жёсткая привязка

    public void generate(int userId) {
        User user = database.getUser(userId);
        logger.info("Отчет для пользователя {}", user.getName());
    }
}
