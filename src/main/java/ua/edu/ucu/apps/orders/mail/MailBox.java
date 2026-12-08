package ua.edu.ucu.apps.orders.mail;

/** Collects what has to be sent; sendAll() writes each letter with its strategy and sends it. TODO: implement. */
public class MailBox {
    private final MailTemplates templates;
    private final MailSender sender;
    private final java.util.List<MailInfo> queued = new java.util.ArrayList<>();

    public MailBox(MailTemplates templates, MailSender sender) {
        this.templates = java.util.Objects.requireNonNull(templates);
        this.sender = java.util.Objects.requireNonNull(sender);
    }

    public void addMailInfo(MailInfo info) {
        queued.add(info);
    }

    public int size() {
        return queued.size();
    }

    /** Sends everything and empties the box. Returns how many letters were sent. */
    public int sendAll() {
        int sent = 0;
        for (MailInfo info : queued) { sender.send(templates.create(info)); sent++; }
        queued.clear();
        return sent;
    }
}
