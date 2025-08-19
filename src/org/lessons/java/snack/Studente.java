package org.lessons.java.snack;

public class Studente {
    private String name;
    private String surname;
    private int age;

    public Studente(String name, String surname, int age) {
        this.name = name;
        this.surname = surname;
        this.age = age;
    }

    public String getFinalString() {
        return name + " " + surname + ", " + age;
    }
}
