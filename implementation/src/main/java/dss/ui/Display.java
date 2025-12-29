package dss.ui;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

import java.util.*;

public class Display {

    private static final Scanner scanner = new Scanner(System.in);

    private final HashMap<Integer, String> optionNames;
    private final HashMap<Integer, Runnable> optionHandlers;
    private final List<String> infoLines; // for non-numbered info
    private final String title;
    private final boolean exitOption;
    private int optionCounter = 0; // to assign numbers consistently

    public Display(String title, boolean exitOption) {
        this.title = title;
        this.exitOption = exitOption;
        this.optionNames = new HashMap<>();
        this.optionHandlers = new HashMap<>();
        this.infoLines = new ArrayList<>();

        if (exitOption) {
            addExitOption("Sair", () -> {});
        }
    }

    public void addInfoLine(String line) {
        infoLines.add(line);
    }

    public void addExitOption(String option, Runnable handler) {
        optionNames.put(optionCounter, option);
        optionHandlers.put(optionCounter, handler);
        optionCounter++;
    }

    public void addOption(String option, Runnable handler) {
        int currentOption = optionCounter;
        optionNames.put(currentOption, option);
        optionHandlers.put(currentOption, () -> {
            handler.run();
            display(); // return to this menu
        });
        optionCounter++;
    }

    public void addOptionOnce(String option, Runnable handler) {
        int currentOption = optionCounter;
        optionNames.put(currentOption, option);
        optionHandlers.put(currentOption, handler); // no redisplay
        optionCounter++;
    }

    public void display() {
        if (optionNames.isEmpty() && infoLines.isEmpty()) {
            System.out.println("Nenhuma opção disponível. Saindo...");
            return;
        }

        String boxTitle = "=== " + title + " ===";
        System.out.println("\n" + boxTitle);

        // Print informational lines first
        for (String line : infoLines) {
            System.out.println(line);
        }

        // Print options
        List<Integer> sortedKeys = new ArrayList<>(optionNames.keySet());
        Collections.sort(sortedKeys); // ensure numeric order
        for (Integer key : sortedKeys) {
            System.out.println(key + ". " + optionNames.get(key));
        }

        System.out.println("=".repeat(boxTitle.length()));

        int choice = getUserChoice();
        if (choice == -1) {
            display(); // invalid input, redisplay menu
            return;
        }

        Runnable handler = optionHandlers.get(choice);
        if (handler != null) {
            handler.run();
        }
    }

    private int getUserChoice() {
        if (optionNames.isEmpty()) return -1;

        int maxOption = Collections.max(optionNames.keySet());
        System.out.print("Digite a sua escolha (0-" + maxOption + "): ");
        String input = scanner.nextLine();

        try {
            int choice = Integer.parseInt(input);
            if (optionNames.containsKey(choice)) {
                return choice;
            }
        } catch (NumberFormatException ignored) {}

        System.out.println("Input inválido. Por favor digite um número válido.");
        return -1;
    }
}
