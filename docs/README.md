# Jarvis User Guide

![Jarvis UI](Ui.png)

Jarvis is your personal task management assistant that helps you keep track of your todos, deadlines, and events. With a simple and intuitive interface, Jarvis makes it easy to organize your tasks and stay on top of your schedule.

## Quick Start

1. Ensure you have Java 17 or above installed on your computer.
2. Download the latest `jarvis.jar` from the releases page.
3. Copy the JAR file to a folder of your choice.
4. Open a terminal or command prompt and navigate to the folder containing the JAR file.
5. Run the application with the command: `java -jar jarvis.jar`
6. The Jarvis GUI will appear. Type your commands in the input box and press Enter to interact with Jarvis.
7. Try your first command: `todo buy groceries`

## Features

### Adding a Todo: `todo`

Adds a simple task without any date or time attached.

**Format:** `todo DESCRIPTION`

**Example:** `todo read book`

**Expected output:**
```
Added ToDo: read book
```

---

### Adding a Deadline: `deadline`

Adds a task with a deadline by which it needs to be completed.

**Format:** `deadline DESCRIPTION /by DATE_TIME`

**Example:** `deadline submit report /by 2026-03-15 1800`

**Expected output:**
```
Added Deadline: submit report (by: Mar 15 2026 6:00 PM)
```

**Note:** Date and time can be specified in various formats:
- `2026-03-15 1800` (YYYY-MM-DD HHmm)
- `2026-03-15` (YYYY-MM-DD)
- `Sunday` or other natural descriptions

---

### Adding an Event: `event`

Adds an event with a start and end time.

**Format:** `event DESCRIPTION /from START_TIME /to END_TIME`

**Example:** `event team meeting /from 2026-03-10 1400 /to 2026-03-10 1600`

**Expected output:**
```
Added Event: team meeting (from: Mar 10 2026 2:00 PM to: Mar 10 2026 4:00 PM)
```

---

### Listing All Tasks: `list`

Shows all tasks currently in your task list.

**Format:** `list`

**Expected output:**
```
Here are the tasks in your list:
1. [T][ ] read book
2. [D][ ] submit report (by: Mar 15 2026 6:00 PM)
3. [E][ ] team meeting (from: Mar 10 2026 2:00 PM to: Mar 10 2026 4:00 PM)
```

**Legend:**
- `[T]` = Todo
- `[D]` = Deadline
- `[E]` = Event
- `[X]` = Task is done
- `[ ]` = Task is not done

---

### Marking a Task as Done: `mark`

Marks a task as completed.

**Format:** `mark TASK_NUMBER`

**Example:** `mark 1`

**Expected output:**
```
Task marked as done.
```

---

### Unmarking a Task: `unmark`

Marks a completed task as not done.

**Format:** `unmark TASK_NUMBER`

**Example:** `unmark 1`

**Expected output:**
```
Task marked as not done.
```

---

### Deleting a Task: `delete`

Removes a task from your task list permanently.

**Format:** `delete TASK_NUMBER`

**Example:** `delete 2`

**Expected output:**
```
Deleted task: [D][ ] submit report (by: Mar 15 2026 6:00 PM)
```

---

### Exiting the Application: `bye`

Closes the Jarvis application.

**Format:** `bye`

**Expected output:**
```
Goodbye! Have a great day!
```

---

### Using a Custom Data File

Jarvis allows you to specify a custom file path for storing your tasks when launching the application.

**Default behavior:** Tasks are saved to `data/tasks.txt`

**Custom data file:** You can initialize Jarvis with a specific data file path programmatically by using the `Jarvis(String filePath)` constructor.

**Example usage:**
```java
Jarvis jarvis = new Jarvis("path/to/custom/tasks.txt");
```

This feature is useful if you want to:
- Keep separate task lists for different projects
- Store your tasks in a custom location
- Use a specific file naming convention

---

## Command Summary

| Command | Format | Example |
|---------|--------|---------|
| Add Todo | `todo DESCRIPTION` | `todo read book` |
| Add Deadline | `deadline DESCRIPTION /by DATE_TIME` | `deadline submit report /by 2026-03-15 1800` |
| Add Event | `event DESCRIPTION /from START /to END` | `event meeting /from Monday 2pm /to Monday 4pm` |
| List Tasks | `list` | `list` |
| Mark Task | `mark TASK_NUMBER` | `mark 1` |
| Unmark Task | `unmark TASK_NUMBER` | `unmark 1` |
| Delete Task | `delete TASK_NUMBER` | `delete 2` |
| Exit | `bye` | `bye` |