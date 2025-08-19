package org.lessons.java.snack;

public class Main {
    public static void main(String[] args) {
        Studente studente = new Studente("Vanessa", "Basso", 26);
        System.out.println(studente.getFinalString());
        System.out.println("-----------------------------");

        BankAccount account = new BankAccount(12200);
        System.out.println(account.getCurrentBalance());
        account.deposit(1200);
        account.withdraw(1300);
        System.out.println(account.getCurrentBalance());

        System.out.println("-----------------------------");

        RegistroStudenti registro = new RegistroStudenti();
        // System.out.println(registro.length());
        Studente studente1 = new Studente("Vanessa", "Basso", 26);
        Studente studente2 = new Studente("Vanessa", "Basso", 26);
        Studente studente3 = new Studente("Andrea", "Maluta", 24);
        Studente studente4 = new Studente("Vanessa", "Basso", 26);
        Studente studente5 = new Studente("Vanessa", "Basso", 26);
        Studente studente6 = new Studente("Vanessa", "Basso", 26);
        Studente studente7 = new Studente("Vanessa", "Basso", 26);

        registro.addRegister(studente1);
        registro.addRegister(studente2);
        registro.addRegister(studente3);
        registro.addRegister(studente4);
        registro.addRegister(studente5);
        registro.addRegister(studente6);
        registro.addRegister(studente7);

        registro.printRegister();

    }
}
