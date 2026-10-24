import java.util.List;

public class ConsoleView implements TaskListener {
    @Override
    public void tasksChanged(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("(no tasks)");
            return;
        }
        for (int i = 0; i < tasks.size(); i++) {
            Task t = tasks.get(i);
            String box = t.isDone() ? "[x]" : "[ ]";
            System.out.println((i + 1) + ". " + box + " " + t.getText());
        }
    }
}
