package ani;

import java.io.IOException;

/**
 * DeleteCommand class for a delete command to be executed.
 */
public class DeleteCommand extends Command {
    private int deleteNum;

    /**
     * DeleteCommand constructor that takes in task to be deleted through task number.
     *
     * @param deleteNum Task number to be deleted.
     */
    public DeleteCommand(int deleteNum) {
        this.deleteNum = deleteNum;
    }

    /**
     * Executes the deletion of task from taskList and storage.
     *
     * @param tasks   Tasks in taskList.
     * @param ui      UI.
     * @param storage Storage in Storage class for tasks present.
     * @throws IOException
     * @throws AniException Exception thrown for invalid task number.
     */
    public String execute(TaskList tasks, Ui ui, Storage storage) throws IOException {

        if (deleteNum > Task.count) {
            throw new AniException("Please enter a valid task number");
        }

        assert deleteNum > 0 : "deleteNum should be positive";
        assert deleteNum <= tasks.len() : "deleteNum should be within the task list size";

        Task removed = tasks.getTask(deleteNum - 1);
        assert removed != null: "Removed tasks should not be null";
        tasks.removeTask(deleteNum - 1);
        Task.count--;

        StringBuilder output = new StringBuilder();
        output.append(ui.showLine()).append("\n");
        output.append("Noted. I've removed this task:\n")
                .append(removed.toString()).append("\n")
                .append("Now you have ").append(Task.count)
                .append(" tasks in the list.\n");
        output.append(ui.showLine());

        storage.store(tasks);
        return output.toString();
    }


    /**
     * Signals whether the command is one that exits.
     *
     * @return Boolean to not exit.
     */
    public boolean isExit() {
        return false;
    }

}
