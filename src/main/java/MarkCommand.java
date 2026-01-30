public class MarkCommand extends Command {
    private int index;

    public MarkCommand(int index) {
        this.index = index;
    }

    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) throws BlueException {
        Task task = tasks.get(index);
        task.mark();
        ui.showTaskMarked(task);
        storage.save(tasks.getTasks());
    }
}
