import java.util.ArrayList;
import java.util.List;

public class TaskListModel {
    private final List<Task> tasks = new ArrayList<>();
    private final List<TaskListener> listeners = new ArrayList<>();

    public void addListener(TaskListener l) {
        listeners.add(l);
    }

    public List<Task> getTasks() {
        return List.copyOf(tasks);
    }

    public void addTask(String text) {
        tasks.add(new Task(text));
        notifyListeners();
    }

    public Task removeTask(int index) {
        Task removed = tasks.remove(index);
        notifyListeners();
        return removed;
    }

    public void insertTask(int index, Task task) {
        tasks.add(index, task);
        notifyListeners();
    }

    public void setDone(int index, boolean done) {
        tasks.get(index).setDone(done);
        notifyListeners();
    }

    private void notifyListeners() {
        for (TaskListener l : listeners) {
            l.tasksChanged(getTasks());
        }
    }
}
