public class Main {
    public static void main(String[] args) {
        TaskListModel model = new TaskListModel();
        ConsoleView view = new ConsoleView();
        TaskController controller = new TaskController(model);

        model.addListener(view);
        controller.run();
    }
}
