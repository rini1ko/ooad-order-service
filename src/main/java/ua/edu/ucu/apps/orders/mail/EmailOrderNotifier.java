package ua.edu.ucu.apps.orders.mail;

import ua.edu.ucu.apps.orders.order.Order;
import ua.edu.ucu.apps.orders.order.OrderObserver;
import ua.edu.ucu.apps.orders.order.OrderStatus;

/** Observer that e-mails the customer about every status change ("Order #7: SHIPPED"). TODO: implement. */
public class EmailOrderNotifier implements OrderObserver {
    private final Client client;
    private final MailSender sender;

    public EmailOrderNotifier(Client client, MailSender sender) {
        this.client = java.util.Objects.requireNonNull(client);
        this.sender = java.util.Objects.requireNonNull(sender);
    }

    @Override
    public void update(Order order, OrderStatus status) {
        sender.send(new Mail(client.getEmail(), "Order #" + order.getId() + ": " + status,
                "Order #" + order.getId() + " is " + status));
    }
}
