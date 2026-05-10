package ru.development.patterns.goodsamples.userrepo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Высокоуровневый модуль
public class UserReport {

    private static final Logger logger = LoggerFactory.getLogger(UserReport.class);
    private final UserRepository repo;

    public UserReport(UserRepository repo) {
        this.repo = repo;
    }

    public void generate(int userId) {
        User user = repo.getUser(userId);
        logger.info("Отчет для пользователя {}", user.getName());
    }


}
