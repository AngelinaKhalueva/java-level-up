package ru.development.patterns.goodsamples.onlineshop;

public class Main {

    public static void main(String[] args) {
        Notifier emailNotifier = new EmailSender();
        Notifier smsNotifier = new SMSSender();

        OrderProcessor processorWithMail = new OrderProcessor(emailNotifier);
        processorWithMail.processOrder(1);

        OrderProcessor processorWithSms = new OrderProcessor(smsNotifier);
        processorWithSms.processOrder(1);
    }
}
