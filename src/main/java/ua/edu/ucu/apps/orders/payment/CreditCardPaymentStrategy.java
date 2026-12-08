package ua.edu.ucu.apps.orders.payment;

/** TODO: accept a 16-digit card number (spaces allowed) that passes the Luhn check; count what was charged. */
public class CreditCardPaymentStrategy implements Payment {
    private final String cardNumber;
    private double charged;

    public CreditCardPaymentStrategy(String cardNumber) {
        this.cardNumber = cardNumber == null ? null : cardNumber.replace(" ", "");
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0 || cardNumber == null || !cardNumber.matches("[0-9]{16}")) return false;
        int sum = 0;
        for (int i = 0; i < cardNumber.length(); i++) {
            int digit = cardNumber.charAt(cardNumber.length() - 1 - i) - '0';
            if ((i & 1) == 1) { digit *= 2; if (digit > 9) digit -= 9; }
            sum += digit;
        }
        if (sum % 10 != 0) return false;
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }
}
