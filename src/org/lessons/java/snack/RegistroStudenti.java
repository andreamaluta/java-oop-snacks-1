package org.lessons.java.snack;

public class RegistroStudenti {
    private String[] registro;

    public RegistroStudenti() {
        registro = new String[0];
    }

    public void addRegister(Studente item) {
        String[] newRegister = new String[registro.length + 1];
        for (int i = 0; i < registro.length; i++) {
            newRegister[i] = registro[i];
        }
        newRegister[newRegister.length - 1] = item.getFinalString();
        registro = newRegister;
    }

    public int length() {
        return registro.length;
    }

    public void printRegister() {
        for (int i = 0; i < registro.length; i++) {
            System.out.println(registro[i]);
        }
    }

}
