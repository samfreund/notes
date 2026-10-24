public class AddTaskCommand implements Command {
    private final TaskListModel model;
    private final String text;
    private int index; // where the task landed

    public AddTaskCommand(TaskListModel model, String text) {
        this.model = model;
        this.text = text;
    }

    @Override
    public void execute() {
        index = model.getTasks().size();
        model.addTask(text);
    }

    @Override
    public void undo() {
        model.removeTask(index);
    }
}
