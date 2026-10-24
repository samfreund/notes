import java.util.Scanner;

public class TaskController {
    private final TaskListModel model;
    private final CommandHistory history = new CommandHistory();
    private final Scanner scanner = new Scanner(System.in);
    private boolean running = true;

    public TaskController(TaskListModel model) {
        this.model = model;
    }

    public void run() {
        while (running) {
            System.out.print("> ");
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                printHelp();
                continue;
            }
            String[] parts = line.split("\\s+", 2);
            String command = parts[0];
            String rest = parts.length > 1 ? parts[1] : "";

            switch (command) {
                case "add" -> {
                    if (rest.isEmpty()) {
                        printHelp();
                    } else {
                        history.run(new AddTaskCommand(model, rest));
                    }
                }
                case "done" -> {
                    Integer index = parseIndex(rest);
                    if (index == null) {
                        printHelp();
                    } else {
                        history.run(new DoneCommand(model, index));
                    }
                }
                case "remove" -> {
                    Integer index = parseIndex(rest);
                    if (index == null) {
                        printHelp();
                    } else {
                        history.run(new RemoveTaskCommand(model, index));
                    }
                }
                case "undo" -> history.undo();
                case "redo" -> history.redo();
                case "quit" -> running = false;
                default -> printHelp();
            }
        }
    }

    /** Parses a 1-based task number, or returns null if invalid. */
    private Integer parseIndex(String arg) {
        try {
            int n = Integer.parseInt(arg.trim());
            if (n < 1 || n > model.getTasks().size()) {
                return null;
            }
            return n - 1;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private void printHelp() {
        System.out.println("Commands: add <text> | done <n> | remove <n> | undo | redo | quit");
    }
}
