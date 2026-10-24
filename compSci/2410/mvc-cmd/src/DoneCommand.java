public class DoneCommand implements Command {
    private final TaskListModel model;
    private final int index;
    private boolean previous;

    public DoneCommand(TaskListModel model, int index) {
        this.model = model;
        this.index = index;
    }

    @Override
    public void execute() {
        previous = model.getTasks().get(index).isDone();
        model.setDone(index, true);
    }

    @Override
    public void undo() {
        model.setDone(index, previous);
    }
}
