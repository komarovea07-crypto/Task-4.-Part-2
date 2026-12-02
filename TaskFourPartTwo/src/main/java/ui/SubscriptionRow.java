package ui;

import model.Subscription;

/** Строка представления: email хранится отдельно от доменной модели, как в исходной БД. */
public class SubscriptionRow {
    private final String email;
    private final Subscription subscription;

    public SubscriptionRow(String email, Subscription subscription) {
        this.email = email;
        this.subscription = subscription;
    }
    public String getEmail() { return email; }
    public Subscription getSubscription() { return subscription; }
}
