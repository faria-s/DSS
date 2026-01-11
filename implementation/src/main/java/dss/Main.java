package dss;

import dss.ui.Interface;

public class Main {
    public static void main(String[] args) {
        if (args.length < 1 || !(args[0].equals("cliente") || args[0].equals("estatisticas") || (args[0].equals("funcionario")))) {
            System.out.println("Uso: ./gradlew run --console=plain --args=\"<cliente|funcionario|estatisticas>\" ");
            return;
        }

        new Interface(args[0]).run();
    }
}