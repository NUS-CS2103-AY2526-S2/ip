# Huhhh User Guide

![Image of Huhhh](./Ui.png)

Huhhh is a chatbot-like application that manages your tasks. You can add, list, mark, unmark, delete, find, tag and untag tasks using simple commands. Your tasks are automatically saved to a file, so you can access them even after restarting the application.

---

## Adding tasks

### Adding a Todo Task: `todo`

Adds a simple task without any date.

**Format:** `todo DESCRIPTION`

**Example:** `todo read book`

**Expected output**
```
Got it. I've added this task:
  [T][ ] read book
Now you have 1 tasks in the list.
```

---

### Adding a Deadline Task: `deadline`

Adds a task that needs to be completed by a specific date. Date specified in `by` is required and should be in the format `YYYY-MM-DD`.

**Format:** `deadline DESCRIPTION /by DATE`

**Example:** `deadline return book /by 2026-02-19`

**Expected output**
```
Got it. I've added this task:
  [D][ ] return book (by: Feb 19 2026)
Now you have 2 tasks in the list.
```

---

### Adding an Event Task: `event`

Adds a task that occurs during a specific date. Both fields `from` and `to` are required, and have no restriction on the date format.

**Format:** `event DESCRIPTION /from DATE /to DATE`

**Example:** `event meeting /from 2026-01-01 /to `

**Expected output:**
```
Got it. I've added this task:
  [E][ ] meeting (from: 2026-01-01 to: 2026-01-02)
Now you have 3 tasks in the list.
```

---

### Listing All Tasks: `list`

Displays all tasks in your task list.

**Format:** `list`

**Example:** `list`

**Expected output:**
```
Here are the tasks in your list:

1. [T][ ] read book
2. [D][ ] return book (by: Feb 19 2026)
3. [E][ ] meeting (from: 2026-01-01 to: 2026-01-02)
```

---

### Marking a Task as Done: `mark`

Marks a specific task as completed.

**Format:** `mark TASK_NUMBER`

**Example:** `mark 1`

**Expected output:**
```
Nice! I've marked this task as done:
  [T][X] read book
```

---

### Unmarking a Task: `unmark`

Marks a specific task as not completed.

**Format:** `unmark TASK_NUMBER`

**Example:** `unmark 1`

**Expected output:**
```
OK, I've marked this task as not done yet:
  [T][ ] read book
```

---

### Deleting a Task: `delete`

Removes a task from your task list.

**Format:** `delete TASK_NUMBER`

**Example:** `delete 2`

**Expected output:**
```
Noted. I've removed this task:
  [D][ ] read book
Now you have 2 tasks in the list.
```

---

### Finding Tasks: `find`

Searches for tasks containing a specific keyword or partial string matching the keyword.

**Format:** `find KEYWORD`

**Example:** `find ret`

**Expected output:**
```
Here are the matching tasks in your list:
1. [D][ ] return book (by: Feb 19 2026)
```

---

### Exiting the Program: `bye`

Exits the Huhhh application.

**Format:** `bye`

**Example:** `bye`

**Expected output:**
```
Bye. Hope to see you again soon!
```

---

### Tagging a task: `tag`

You can add tags to your tasks for better organization. Tags are added at the end of the task description, prefixed with a `#`.

**Format:** `tag TASK_NUMBER #label`

**Example:** `tag 1 #reading`

**Expected output:**
```
Noted. I've tagged this task:
  [D][ ] return book (#reading) (by: Feb 19 2026)
```

---

### Untagging a task: `untag`

You can remove an added tags to your tasks. If you remove a tag that is invalid, nothing will happen.

**Format:** `untag TASK_NUMBER #label`

**Example:** `untag 1 #reading`

**Expected output:**
```
Noted. I've removed tag(s) from this task:
  [D][ ] return book (by: Feb 19 2026)
```

---
## Command Summary

| Command | Format | Example                           |
|---------|--------|-----------------------------------|
| **Todo** | `todo DESCRIPTION` | `todo read book`                  |
| **Deadline** | `deadline DESCRIPTION /by DATE` | `deadline thing /by 2026-01-25`   |
| **Event** | `event DESCRIPTION /from START /to END` | `event meeting /from 2pm /to 4pm` |
| **List** | `list` | `list`                            |
| **Mark** | `mark TASK_NUMBER` | `mark 1`                          |
| **Unmark** | `unmark TASK_NUMBER` | `unmark 1`                        |
| **Delete** | `delete TASK_NUMBER` | `delete 2`                        |
| **Tag** | `tag TASK_NUMBER #label` | `tag 1 #reading`                  |
| **Untag** | `untag TASK_NUMBER #label` | `untag 1 #reading`                |
| **Find** | `find KEYWORD` | `find book`                       |
| **Exit** | `bye` | `bye`                             |

## Notes

- Task numbers start from 1.
- Date format for deadlines and events should follow: `YYYY-MM-DD`
- All commands are case-insensitive.
- Your tasks are automatically saved to `./data/huhhh.txt` after each operation.
- If there is an error in reading the stored tasks, Huhhh will start with an empty task list.