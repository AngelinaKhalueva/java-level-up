package ru.development.patterns.badsamples.onlineshop;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Высокоуровневый модуль
public class OrderProcessor {

    private static final Logger logger = LoggerFactory.getLogger(OrderProcessor.class);

    // Жесткая зависимость от другого класса
    private final EmailSender notifier = new EmailSender();

    public void proccessOrder(int orderId) {
        logger.info("Заказ №" + orderId + " обработан.");
        notifier.send("Заказ №" + orderId + " подтвержден.");
    }
}
