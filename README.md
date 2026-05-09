# Task / To-Do Manager (Console OOP Project)

**Source repository:** [github.com/Nabilhassan12345/oop-task-manager](https://github.com/Nabilhassan12345/oop-task-manager)

This is a Java console-based OOP project for university submission.

## Team Information

- Group Name: `TODO`
- Topic: `Task/To-Do Manager (categories & priorities)`
- Student 1: `TODO_NAME` - `TODO_ID`
- Student 2: `TODO_NAME` - `TODO_ID`
- Student 3 (optional): `TODO_NAME` - `TODO_ID`
- Student 4 (optional): `TODO_NAME` - `TODO_ID`
- Project Leader: `TODO_NAME`

## How To Run

From the project root:

```bash
cd src
javac *.java
java Main
```

## Implemented Features

- Add task
- List tasks
- Delete task by ID
- Mark task as completed
- Search tasks by title
- Filter tasks by category
- Update task details
- Show statistics (total, completed, pending)
- Sort tasks by priority then ID
- Sort tasks by ID
- Save tasks to file
- Load tasks from file (including startup load)

## Project Structure

```text
oop-task-manager/
  README.md
  src/
    Main.java
    Task.java
    TaskManager.java
    CategoryManager.java
    InputHelper.java
    FileManager.java
```

## OOP and Data Structures

- Encapsulation: all class fields are private.
- Overloaded constructors: implemented in `Task`.
- Method decomposition: `Main` handles menu flow only, core logic is in managers/helpers.
- `ArrayList<Task>`: used as main dynamic task storage in `TaskManager`.
- `String[]`: used meaningfully for fixed categories in `CategoryManager`.

## Exception Handling and Robustness

- `InputHelper` uses `try/catch` and retry loops for safe input handling.
- Invalid numeric and text input is handled with clear messages.
- File operations handle missing files and I/O failures safely.
- File loading reports skipped invalid records and continues safely.
- Save operation creates a `.bak` backup when overwriting an existing data file.

## File Format

Task data is stored in `tasks_data.txt` using this header:

```text
id|title|category|priority|completed
```

Example record:

```text
1|Prepare OOP report|Study|HIGH|false
```

## Rubric Mapping (Quick)

- OOP structure and encapsulation: `Task`, `TaskManager`, `CategoryManager`, `InputHelper`, `FileManager`
- ArrayList usage: main storage and operations in `TaskManager`
- Array usage: categories as `String[]` in `CategoryManager`
- Exceptions and robustness: centralized in `InputHelper` and `FileManager`
- Minimum features: add/list/delete/update/complete/search/statistics/sort/filter
- Bonus File I/O: save/load + startup load + validation and backup

## UML Class Diagram

- Editable UML source is included at `docs/UML_Class_Diagram.puml`.
- For submission, export this UML into image or PDF and include it in your final package.
- Recommended export format: **PNG** for easy viewing during discussions.
- If your instructor explicitly requests PDF, export a PDF as well.
