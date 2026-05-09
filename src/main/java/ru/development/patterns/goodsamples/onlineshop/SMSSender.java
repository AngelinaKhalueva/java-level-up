package ru.development.patterns.goodsamples.onlineshop;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Низкоуровневый модуль
public class SMSSender implements Notifier {
    private static final Logger logger = LoggerFactory.getLogger(SMSSender.class);

    @Override
    public void send(String message) {
        logger.info("Отправка смс: {}", message);
    }
}
