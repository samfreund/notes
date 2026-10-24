public class RemoveTaskCommand implements Command {
    private final TaskListModel model;
    private final int index;
    private Task removed;

    public RemoveTaskCommand(TaskListModel model, int index) {
        this.model = model;
        this.index = index;
    }

    @Override
    public void execute() {
        removed = model.removeTask(index);
    }

    @Override
    public void undo() {
        model.insertTask(index, removed);
    }
}
