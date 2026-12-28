import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Hashtable;
import java.util.Scanner;

public class TuringMachine {

    public static void main(String[] args) {
        switch (args.length) {
            case 4:
                File transitionsFile = new File(args[0]);
                File initialTapeInput = new File(args[1]);
                File finalOutput = new File(args[2]);
                int steps = Integer.parseInt(args[3]);

                Hashtable<String, String> transitionsTable = new Hashtable<>();
                char[] tape = new char[steps];

                // Load transition rules from file
                loadTransitions(transitionsFile, transitionsTable);

                // Initialize tape with input
                String input = readInput(initialTapeInput);
                tape[0] = 'b'; // Blank symbol
                for (int i = 0; i < input.length(); i++) {
                    tape[i + 1] = input.charAt(i);
                }

                // Execute Turing machine
                String result = execute(transitionsTable, tape, steps);
                try {
                    FileWriter writer = new FileWriter(finalOutput);
                    writer.write(result);
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                break;
            default:
                System.err.println("Wrong Number of Flags");
        }
    }

    // Execute Turing machine
    public static String execute(Hashtable<String, String> transitionsTable, char[] tape, int steps) {
        String state = "q1"; // Initial state
        int cell = 1; // Current cell index
        char currentSymbol;
        String[] transition;

        // Iterate through steps
        for (int i = 0; i < steps - 1; i++) {
            currentSymbol = tape[cell];

            // Check if transition exists for current state and symbol
            if (transitionsTable.containsKey(state + " " + currentSymbol)) {
                // Get transition details
                transition = transitionsTable.get(state + " " + currentSymbol).split("\\s+");
                state = transition[0]; // Next state
                tape[cell] = transition[1].charAt(0); // Write symbol

                // Move tape head
                switch (transition[2]) {
                    case "L":
                        cell--; // Move left
                        break;
                    case "R":
                        cell++; // Move right
                        break;
                    default:
                        // Do nothing for 'S' (stay in place)
                }
            } else {
                return "Halted Improperly in " + (i + 1) + " steps";
            }
        }
        return "Machine halted properly within the maximum number of transitions.";
    }

    // Load transition rules from file
    public static void loadTransitions(File file, Hashtable<String, String> transitionsTable) {
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split("\\s+");
                if (parts.length == 5) {
                    String key = parts[0] + " " + parts[1]; // State and symbol
                    String value = parts[2] + " " + parts[3] + " " + parts[4]; // Next state, write symbol, move direction
                    transitionsTable.put(key, value);
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    // Read input from file
    public static String readInput(File file) {
        StringBuilder input = new StringBuilder();
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                input.append(scanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return input.toString();
    }
}
