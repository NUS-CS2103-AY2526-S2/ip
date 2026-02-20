# Jarvis User Guide

![Jarvis UI](Ui.png)

Jarvis is your personal task management assistant that helps you keep track of your todos, deadlines, and events. With a simple and intuitive interface, Jarvis makes it easy to organize your tasks and stay on top of your schedule.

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