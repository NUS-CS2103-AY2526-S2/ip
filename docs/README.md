# Krex User Guide

Krex is a lightweight task tracker chatbot with a GUI. It allows you to manage todos, deadlines, and events in a simple and intuitive way. Tasks are saved automatically, so your data persists between runs.

![Krex UI](Ui.png)

---

## Quick Start

1. Download the latest `*-all.jar` file from the GitHub Release.
2. Ensure you are using **Java 17**:

   ```bash
   java -version
   ```

3. Run the application:

   ```bash
   java -jar krex-all.jar
   ```

4. Type commands into the input box and press **Enter**.

---

## Features

---

## Add a Todo

Adds a simple task without a date.

**Format**

```
todo <description>
```

**Example**

```
todo read book
```

**Expected Output**

```
Added todo: read book
```

---

## Add a Deadline

Adds a task with a due date. An optional location can be specified.

**Format**

```
deadline <description> /by <yyyy-mm-dd> [/at <location>]
```

**Examples**

```
deadline submit report /by 2026-02-20
deadline project milestone /by 2026-02-20 /at NUS
```

**Expected Output**

```
Added deadline: submit report (by: 2026-02-20)
```

---

## Add an Event

Adds an event with a start and end time. An optional location can be specified.

**Format**

```
event <description> /from <start> /to <end> [/at <location>]
```

**Examples**

```
event project meeting /from 2pm /to 4pm
event hackathon /from 9am /to 6pm /at COM3
```

**Expected Output**

```
Added event: project meeting (from: 2pm to: 4pm)
```

---

## List Tasks

Displays all tasks in the list.

**Format**

```
list
```

---

## Mark a Task as Done

Marks a task as completed.

**Format**

```
mark <index>
```

**Example**

```
mark 2
```

---

## Unmark a Task

Marks a task as not completed.

**Format**

```
unmark <index>
```

---

## Delete a Task

Deletes a task from the list.

**Format**

```
delete <index>
```

---

## Find Tasks

Finds tasks containing a keyword.

**Format**

```
find <keyword>
```

**Example**

```
find report
```

---

## Error Handling

Krex handles common user mistakes gracefully:

- If an invalid command is entered, Krex will display a helpful error message.
- If an index is out of range, Krex will inform the user.
- If the data file cannot be found, Krex will create a new one automatically.

---

## Data Storage

- Tasks are automatically saved after every modification.
- Data persists between runs.
- If the save file is corrupted, Krex will display a clear error message instead of crashing.

---

## AI Usage Declaration

I have used ChatGPT as an AI tool during this iP for assistance.