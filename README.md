# Task Tracker

Java command-line task manager demonstrating in-memory task creation, listing, completion and deletion.

## Features

- Add a task with a title and description.
- List tasks and their completion state.
- Complete or remove a task by its current list number.
- Task numbers are list positions; tasks are stored only for the current process.

## Run locally

Requires a JDK.

```sh
javac Task.java TaskTracker.java
java TaskTracker
```

`Task.java` models a task; `TaskTracker.java` contains the menu and operations.

## Author

[Indira Keerthana](https://github.com/IndiraKeerthana)
