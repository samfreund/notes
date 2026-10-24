import java.util.List;

public interface TaskListener {
    void tasksChanged(List<Task> tasks);
}
