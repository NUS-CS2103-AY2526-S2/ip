public class DeleteCommand extends Command {
    private int index;

    public DeleteCommand(int index) {
        this.index = index;
    }

    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) throws BlueException {
        Task removed = tasks.remove(index);
        ui.showTaskDeleted(removed, tasks.size());
        storage.save(tasks.getTasks());
    }
}
