# Ferdi User Guide

**Ferdi** is a task management chatbot designed to help you organize your to-dos, deadlines, and events efficiently. With Ferdi, you can create, track, and manage your tasks through a simple and intuitive chat interface.

## Table of Contents
- [Quick Start](#quick-start)
- [Commands](#commands)
- [Examples](#examples)

## Quick Start

1. Launch Ferdi
2. Type commands to manage your tasks
3. Type `bye` to exit

## Commands

### 1. View All Tasks: `list`
Shows all tasks in your task list.

**Usage:** `list`

**Example:**
```
list
```

**Expected Output:**
```
Here are the tasks in your list:
1. [T][ ] Buy groceries
2. [D][X] Submit report (by: Feb 20 2026)
3. [E][ ] Team meeting (from: Feb 19 2026 to: Feb 19 2026)
```

---

### 2. Add a To-Do: `todo`
Adds a simple to-do task with just a description.

**Usage:** `todo TASK_DESCRIPTION`

**Example:**
```
todo Buy groceries
```

**Expected Output:**
```
Got it. I've added this task:
  [T][ ] Buy groceries
Now you have 1 tasks in the list.
```

---

### 3. Add a Deadline: `deadline`
Adds a task with a specific deadline.

**Usage:** `deadline TASK_DESCRIPTION /by YYYY-MM-DD`

**Example:**
```
deadline Submit report /by 2026-02-20
```

**Expected Output:**
```
Got it. I've added this task:
  [D][ ] Submit report (by: Feb 20 2026)
Now you have 2 tasks in the list.
```

---

### 4. Add an Event: `event`
Adds a task for an event with a start and end date.

**Usage:** `event EVENT_DESCRIPTION /from YYYY-MM-DD /to YYYY-MM-DD`

**Example:**
```
event Team meeting /from 2026-02-19 /to 2026-02-19
```

**Expected Output:**
```
Got it. I've added this task:
  [E][ ] Team meeting (from: Feb 19 2026 to: Feb 19 2026)
Now you have 3 tasks in the list.
```

---

### 5. Mark Task as Done: `mark`
Marks a task as completed.

**Usage:** `mark TASK_NUMBER`

**Example:**
```
mark 1
```

**Expected Output:**
```
Nice! I've marked this task as done:
[T][X] Buy groceries
```

---

### 6. Unmark Task: `unmark`
Marks a completed task as incomplete.

**Usage:** `unmark TASK_NUMBER`

**Example:**
```
unmark 1
```

**Expected Output:**
```
OK, I've marked this task as not done yet:
[T][ ] Buy groceries
```

---

### 7. Find Tasks: `find`
Searches for tasks containing a specific keyword.

**Usage:** `find KEYWORD`

**Example:**
```
find report
```

**Expected Output:**
```
Here are the matching tasks in your list:
1. [D][ ] Submit report (by: Feb 20 2026)
```

---

### 8. Update a Task: `update`
Updates the deadline or event dates for existing tasks.

**Usage:** `update TASK_NUMBER /by NEW_DATE` (for deadlines)
**Usage:** `update TASK_NUMBER /from NEW_DATE /to NEW_DATE` (for events)

**Example:**
```
update 2 /by 2026-02-21
```

**Expected Output:**
```
Got it. I've updated this task:
  [D][ ] Submit report (by: Feb 21 2026)
```

---

### 9. Exit: `bye`
Exits the chatbot and saves your tasks.

**Usage:** `bye`

---

## Examples

**Example Session:**
```
list
todo Buy milk
deadline Pay rent /by 2026-02-25
event Conference /from 2026-03-01 /to 2026-03-03
mark 1
find milk
unmark 1
list
bye
```

---

## Notes
- Dates must be in `YYYY-MM-DD` format
- Task numbers are based on the order they appear in your list
- All changes are automatically saved to your local storage