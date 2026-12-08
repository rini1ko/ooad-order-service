package ua.edu.ucu.apps.orders.mail;

/**
 * Picks the strategy by mail code. BIRTHDAY and GIFT are registered in the constructor;
 * a code without a template is an IllegalArgumentException. TODO: implement (no switch on the code).
 */
public class MailTemplates {
    private final java.util.Map<MailCode, MailTemplate> templates = new java.util.EnumMap<>(MailCode.class);

    public MailTemplates() {
        register(MailCode.BIRTHDAY, new BirthdayMail());
        register(MailCode.GIFT, new GiftMail());
    }

    public final void register(MailCode code, MailTemplate template) {
        templates.put(java.util.Objects.requireNonNull(code), java.util.Objects.requireNonNull(template));
    }

    public Mail create(MailInfo info) {
        MailTemplate template = templates.get(info.mailCode());
        if (template == null) throw new IllegalArgumentException("No template registered for " + info.mailCode());
        return template.create(info.client());
    }
}
