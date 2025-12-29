package dss;

import dss.ui.Interface;

public class Main {
    public static void main(String[] args) {
        if (args.length < 1 || !(args[0].equals("cliente") || args[0].equals("gerente") || (args[0].equals("admin")))) {
            System.out.println("Uso: ./gradlew run --args=\"<cliente|gerente|admin>\" ");
            return;
        }

        new Interface(args[0]).run();
    }
}