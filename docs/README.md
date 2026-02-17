# PingguPro User Guide

![Product screenshot](Ui.png)

Meet **PingguPro**, a chatbot meant to keep track of your tasks!
It's 
- text-based
- easy to learn
- *SUPER FAST* to use!

***

# Features
- Add tasks (Todos, Deadlines, Events)
- List tasks
- Mark / Unmark tasks as completed
- Delete tasks
- Find tasks by keyword
## Adding todos

Adds a Todo task to your task list, with uncompleted status.

Todos only have a description.

Format: `todo DESCRIPTION`

Example input:
- `todo Read book`
- `todo Complete Math homework` 

Example output:
```
[T][] Read book
```

## Adding deadlines

Adds a Deadline task to your task list, with uncompleted status.

Deadlines have a description and a due date.

Format: `deadline DESCRIPTION /by YYYY-MM-DD`
- All fields must be provided.

Example input:
- `deadline Math project /by 2026-01-20`

Example output:
```
[D][] Math project (by: Jan 20 2026)
```

## Adding Events

Adds an Event task to your task list, with uncompleted status.

Events have a description, start and end date.

Format: `event DESCRIPTION /from YYYY-MM-DD /to YYYY-MM-DD`
- All fields must be provided.
- Date for `/to YYYY-MM-DD` must end after the start date `/from YYYY-MM-DD`

Example input:
- `event Science Fair /from 2026-01-20 /to 2026-01-21`

Example output:
```
[E][] Science Fair (from: Jan 20 2026 to: Jan 21 2026)
```
## Listing tasks

Lists all tasks in your task list.

Format: `list`

## Mark and Unmark tasks

Marks or unmarks task as completed or uncompleted, respectively.

Format: `mark INDEX` or `unmark INDEX`
- Marks or unmarks task at the specific index.
- Index refers to task number that is shown on displayed task list.
- Index must be a positive integer.

Example input:
```
mark 1
```
Example output:
```
[T][X] Read book
```

Example input:
```
unmark 1
```
Example output:
```
[T][] Read book
```

## Delete tasks

Deletes a task from your task list.

Format: `delete INDEX`
- Deletes task at the specific index.
- Index refers to task number that is shown on displayed task list.
- Index must be a positive integer.

Example input:
`delete 1` deletes the first task in your task list.

## Find tasks

Find a task based on keywords.

Format: `find KEYWORD`
- Keyword is case-insensitive, e.g. `BOOK` will match to `book`
- All tasks containing the keyword will be shown<br> e.g. `book` will show
results containing `book` and `books`

## Exit

Exits program after a short delay.

Format: `bye`