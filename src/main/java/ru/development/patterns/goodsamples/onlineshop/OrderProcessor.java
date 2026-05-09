package ru.development.patterns.goodsamples.onlineshop;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Высокоуровневый модуль зависит только от интерфейса
public class OrderProcessor {
    private static final Logger logger = LoggerFactory.getLogger(OrderProcessor.class);
    private final Notifier notifier;

    // Внедрение зависимости через конструктор
    public OrderProcessor(Notifier notifier) {
        this.notifier = notifier;
    }

    public void processOrder(int orderId) {
        logger.info("Заказ №{} обработан", orderId);
        notifier.send("Заказ №" + orderId + " подтвержден.");
    }

}
