package com.amigoscode._6_functionalinterfaces._2_functionalinterfaces;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class Exercise {
    public static void main(String[] args) {
        // sendEmail("hello@amigoscode.com");
        sendEmailConsumer.accept("jamila@amigoscode.com");

        List<String> emails = List.of(
                "hello@amigoscode.com",
                "foo@amigoscode.com",
                "bar@amigoscode.com"
        );

        emails.forEach(Exercise::sendEmail);
        // emails.forEach(email -> sendEmail(email));

        sendingConsumer.accept("sar@@amigoscode.com", "hello@@amigoscode.com");

    }

    static BiConsumer<String, String> sendingConsumer =
            (from, to) -> System.out.printf("sending from %s email to %s", from, to);

    static Consumer<String> sendEmailConsumer =
            email -> System.out.println("sending email to " + email);

    static void sendEmail(String email) {
        System.out.println("sending email to " + email);
    }
}
