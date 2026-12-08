package ua.edu.ucu.apps.orders.mail;

/** TODO: see MailTest and the README for the subject and the text. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        return new Mail(client.getEmail(), "Happy birthday!", MailTemplate.greeting(client) + " Wishing you a wonderful birthday!");
    }
}
