package ua.edu.ucu.apps.orders.mail;

/** A customer. TODO: ids are assigned automatically, in order, starting from 0. */
public class Client {
    private static int nextId;
    private final int id;
    private final String name;
    private final int age;
    private final Sex sex;
    private final String email;

    public Client(String name, int age, Sex sex, String email) {
        synchronized (Client.class) { this.id = nextId++; }
        this.name = name; this.age = age; this.sex = sex; this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Sex getSex() {
        return sex;
    }

    public String getEmail() {
        return email;
    }
}
