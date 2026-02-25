# Luna User Guide

<p align="center">
  <img src="Ui.png" width="500">
</p>

## Introduction

**Luna** is a desktop task-tracking chatbot that helps you manage your todos, deadlines, and events through simple text commands. Luna supports both full commands and short aliases for faster typing.

---

## Command Summary

| Action       | Command Format                   | Alias |
| ------------ | -------------------------------- | ----- |
| List tasks   | `list`                           | `ls`  |
| Add todo     | `todo DESC`                      | `t`   |
| Add deadline | `deadline DESC /by DATE`         | `d`   |
| Add event    | `event DESC /from START /to END` | `e`   |
| Mark task    | `mark INDEX`                     | `m`   |
| Unmark task  | `unmark INDEX`                   | `u`   |
| Delete task  | `delete INDEX`                   | `del` |
| Find tasks   | `find WORD`                      | `f`   |
| Exit Luna    | `bye`                            | `q`   |


---

## Notes

* Task numbers start from **1**.
* Commands are **case-insensitive**.
* Extra spaces are ignored.
* Invalid formats will show an error message explaining why.

---

## Features

### View all tasks

Shows the full task list.

```
list
```

Alias:

```
ls
```

---

### Add a Todo

Adds a simple task.

```
todo <description>
```

Example:

```
todo read book
```

Alias:

```
t read book
```

---

### Add a Deadline

Adds a task with an end date.

```
deadline <description> /by <date>
```

Example:

```
deadline submit report /by 2026-03-01
```

Alias:

```
d submit report /by 2026-03-01
```

---

### Add an Event

Adds a task with a start and end date.

```
event <description> /from <startDate> /to <endDate>
```

Example:

```
event project meeting /from Mon 2pm /to 4pm
```

Alias:

```
e project meeting /from Mon 2pm /to 4pm
```

---

### Mark a task as done

Marks the specified task as completed.

```
mark <task number>
```

Example:

```
mark 2
```

Alias:

```
m 2
```

---

### Unmark a task

Marks the task as not done.

```
unmark <task number>
```

Example:

```
unmark 2
```

Alias:

```
u 2
```

---

### Delete a task

Removes a task from the list.

```
delete <task number>
```

Example:

```
delete 3
```

Alias:

```
del 3
```

---

### Find tasks

Searches for tasks containing a keyword.

```
find <keyword>
```

Example:

```
find book
```

Alias:

```
f book
```

---

### Exit Luna

Closes the application.

```
bye
```

Alias:

```
q
```
