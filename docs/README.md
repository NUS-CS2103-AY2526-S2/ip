# Shade - User Guide

**Shade** is a desktop application for managing tasks, optimized for use via a Command Line Interface (CLI) while providing the benefits of a sleek Graphical User Interface (GUI). If you can type fast, Shade can get your task management done faster than traditional GUI apps.

## Quick Start

1. Ensure you have Java `17` or above installed on your Computer.
2. Download the latest `shade.jar` from the [latest releases](https://github.com/bitxer/ip/releases).
3. Copy the file to the folder you want to use as the home folder for Shade.
4. Open a command terminal, `cd` into the folder you put the jar file in, and use the `java -jar shade.jar` command to run the application.
5. The GUI similar to the below should appear in a few seconds.

![Ui Screenshot](Ui.png)

*(Note: Ensure a screenshot of your full GUI window is saved exactly as `Ui.png` in the same `docs/` folder as this file. Do not stitch multiple screenshots together, and ensure "Shade" is visible in the title bar).*

## Features

### Adding a ToDo task: `todo`
Adds a basic task without any date or time attached to it.
* **Format:** `todo DESCRIPTION`
* **Example:** `todo read software engineering textbook`

### Adding a Deadline task: `deadline`
Adds a task that needs to be done before a specific date/time.
* **Format:** `deadline DESCRIPTION /by DATETIME`
* **Example:** `deadline submit iP week 6 /by 2026-02-28 2359`

### Adding an Event task: `event`
Adds a task that starts at a specific time and ends at a specific time.
* **Format:** `event DESCRIPTION /from DATETIME /to DATETIME`
* **Example:** `event CS2103 lecture /from 2026-02-27 1600 /to 2026-02-27 1800`

### Listing all tasks: `list`
Shows a list of all tasks currently in the task list.
* **Format:** `list`

### Marking a task as done: `mark`
Marks the specified task in the list as completed.
* **Format:** `mark INDEX`
* **Example:** `mark 1` marks the 1st task in the list as done.

### Unmarking a task: `unmark`
Marks the specified task in the list as not done.
* **Format:** `unmark INDEX`
* **Example:** `unmark 1` unmarks the 1st task in the list.

### Deleting a task: `delete`
Deletes the specified task from the task list.
* **Format:** `delete INDEX`
* **Example:** `delete 2` removes the 2nd task in the list.

### Finding tasks: `find`
Finds tasks whose description contains the given keyword.
* **Format:** `find KEYWORD`
* **Example:** `find book` returns all tasks containing the word "book".

### Exiting the program: `bye`
Exits the application.
* **Format:** `bye`

## Data Storage

Shade data is saved in the hard disk automatically after any command that changes the data (e.g., adding, deleting, or marking a task). There is no need to save manually. The data file is located in the `./data/` directory relative to where the application is launched.