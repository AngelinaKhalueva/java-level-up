package ru.development.patterns.badsamples.onlineshop;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EmailSender {

    private static final Logger logger = LoggerFactory.getLogger(EmailSender.class);

    public void send(String message) {
        logger.info("Отправка email: {}", message);
    }
}
