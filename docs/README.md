# Iris User Guide

![Product Screenshot](https://lzynatalie.github.io/ip/Ui.png)

Need an assistant to help you manage your tasks? **Iris** has got you covered!

Iris is an interactive chatbot designed to help you manage your tasks efficiently. 
With Iris, you can easily **add, view, and find** your tasks using simple commands.

* [Features](#features)
  * [Listing tasks: `list`](#listing-tasks-list)
  * [Adding a to-do: `todo`](#adding-a-to-do-todo)
  * [Adding a deadline: `deadline`](#adding-a-deadline-deadline)
  * [Adding an event: `event`](#adding-an-event-event)
  * [Marking a task as done: `mark`](#marking-a-task-as-done-mark)
  * [Unmarking a task: `unmark`](#unmarking-a-task-unmark)
  * [Deleting a task: `delete`](#deleting-a-task-delete)
  * [Finding tasks: `find`](#finding-tasks-find)
  * [Getting reminders: `remind`](#getting-reminders-remind)
  * [Clearing all tasks: `clear`](#clearing-all-tasks-clear)
  * [Saving the data](#saving-the-data)
* [Command summary](#command-summary)
___

# Features

## Listing tasks: `list`

Displays all the tasks in the task list.

Format: `list`


## Adding a to-do: `todo`

Adds a to-do task to the task list.

Format: `todo <description>`

Examples:
* `todo Buy groceries`
* `todo Finish homework`


## Adding a deadline: `deadline`

Adds a deadline task to the task list.

Format: `deadline <description> /by <due date>`

Examples:
* `deadline Submit assignment /by 2026-02-20 23:59`
* `deadline Pay bills /by 2026-06-06 17:00`


## Adding an event: `event`

Adds an event task to the task list.

Format: `event <description> /from <start> /to <end>`

Examples:
* `event Team meeting /from 2026-03-15 14:00 /to 2026-03-15 15:00`
* `event Birthday party /from 2026-04-10 18:00 /to 2026-04-10 21:00`


## Marking a task as done: `mark`

Marks a task as completed.

Format: `mark <task number>`

Examples:
* `mark 1`
* `mark 3`


## Unmarking a task: `unmark`

Marks a task as not completed.

Format: `unmark <task number>`

Examples:
* `unmark 1`
* `unmark 3`


## Deleting a task: `delete`

Deletes a task from the task list.

Format: `delete <task number>`

Examples:
* `delete 2`
* `delete 4`


## Finding tasks: `find`

Finds tasks that match a given keyword.

Format: `find <keyword>`

Examples:
* `find groceries`
* `find meeting`


## Getting reminders: `remind`

Displays tasks that are due within a week.

Format: `remind`


## Clearing all tasks: `clear`

Deletes all tasks from the task list.

Format: `clear`


## Saving the data

Task data are saved in the hard disk automatically after any command that changes the data. 
There is no need to save manually.
___

# Command summary

| Command                                       | Description |
|-----------------------------------------------|-------------|
| `list`                                        | Displays all tasks in the task list. |
| `todo <description>`                          | Adds a to-do task with the specified description. |
| `deadline <description> /by <due date>`       | Adds a deadline task with the specified description and due date. |
| `event <description> /from <start> /to <end>` | Adds an event task with the specified description, start time, and end time. |
| `mark <task number>`                          | Marks the specified task as completed. |
| `unmark <task number>`                        | Marks the specified task as not completed. |
| `delete <task number>`                        | Deletes the specified task from the task list. |
| `find <keyword>`                              | Finds tasks that match the specified keyword. |
| `remind`                                      | Displays tasks that are due within a week. |
| `clear`                                       | Deletes all tasks from the task list. |