# Taskly

## Project Overview

Taskly is a Java-based task management program designed to help
students organize their assignments and manage their academic workload.
Users can add assignments, organize tasks by course, view upcoming
assignments, and mark assignments as completed.

The program uses a text-based menu and follows the
Model-View-Controller (MVC) design pattern. Each course stores its
assignments in a queue using Java's built-in LinkedList.

## Project Features

- Add and store assignments for multiple courses.
- Store assignment names, estimated completion times, and due dates.
- View assignments for a specific course.
- View and remove the next assignment in a course queue.
- Sort assignments by due date without modifying the original queue.
- Mark assignments as completed without immediately removing them.
- Validate user input and handle invalid values.
- Test model and controller functionality using JUnit.

## System Design

Taskly follows the Model-View-Controller (MVC) design pattern
to separate user interaction from the program's data and logic.

### Model

- `Task.java`: Stores assignment information, including the
  assignment name, estimated minutes, due date, and completion status.
- `Course.java`: Stores and manages a queue of Task objects
  for an individual course.

### View

- `TasklyView.java`: Handles user input through Scanner,
  displays the menu, and prints program results.

### Controller

- `TasklyController.java`: Manages courses and assignments
  and connects the view to the model.

### Driver

- `TasklyDriver.java`: Provides a separate way to interact
  with and demonstrate the program's functionality.

## Changes From Our Original Specification

Our original specification planned for a custom LinkedQueue,
an ArrayList to store courses, and a TasklyManager class.

During development, we decided to use Java's built-in LinkedList
through the Queue interface instead of creating our own queue.
This allowed us to focus more on the functionality of Taskly.

We also switched to a HashMap to make it easier to access
courses by their names. The functionality of TasklyManager
was moved into TasklyController to simplify the controller
structure.

Another change was storing due dates as Strings instead of
LocalDate objects. Date validation and parsing were added
to support valid dates and sorting.

Although our implementation changed throughout the project,
our original goal of helping students manage assignments
remained the same.

## D4 Change Feature

Our change feature for Deliverable 4 was assignment completion
tracking. This feature allows users to mark assignments as
completed without immediately removing them from their course queue.

Implementing this feature required changes across our main classes:

- `Task.java` stores the completion status of an assignment.
- `Course.java` locates and completes the appropriate task.
- `TasklyController.java` connects the completion functionality
  to the appropriate course.
- `TasklyView.java` provides access to the completion feature
  through the user interface.

We also added JUnit tests to check completion functionality
and related edge cases.

## Stretch Goals

Our original stretch goals included completion tracking,
course filtering, priority levels, deadline warnings,
and editing or deleting assignments.

We implemented completion tracking and the ability to view
assignments for individual courses. We also implemented
removal of assignments through the course queue.

Our main priority was completing the core functionality
before implementing additional optional features.

## Testing and Input Validation

We created JUnit test classes to test the functionality
of our model and controller independently of the view.

Our tests cover areas such as:

- Task creation and assignment information.
- Invalid assignment names and estimated minutes.
- Due-date validation.
- Adding and removing tasks from queues.
- Empty queues and nonexistent courses.
- Assignment completion tracking.
- Duplicate task names.

Keeping the model separate from the view allowed us to
test the task and course functionality without running
the text-based menu.

## Final Reflection

Throughout the development of Taskly, we gained a better
understanding of separation of concerns and how MVC works
in an actual program.

Keeping the model and view separate made it easier to
test individual classes and identify errors. However,
MVC sometimes added extra work because even simple
features required communication between multiple classes.

Adding our completion tracking feature during Deliverable 4
showed us how a single feature could affect several parts
of the program.

If we started the project again, we would establish clearer
method responsibilities, finalize our data structures earlier,
and begin writing JUnit tests alongside our implementation.

Individual reflections are included in the `writeups/` folder
of our repository.

## Final Attribution

The following table lists the classes and test files in
our project and the contributions of each group member.

| Class or Test File | Contributor(s) | Contribution |
|---|---|---|
| `Task.java` | Aneesh & Matias | Developed and revised task fields, methods, validation, and completion functionality. |
| `Course.java` | Aneesh & Emma | Developed and revised course management, queue operations, and task functionality. |
| `TasklyController.java` | Emma & Aneesh | Developed and revised course and task management and connected functionality to the model. |
| `TasklyView.java` | Matias & Aneesh | Developed and revised Scanner input, menu options, and user interaction. |
| `TasklyDriver.java` | Aneesh | Developed the driver class to run the program and demonstrate its core functionality. |
| `TasklyControllerTest.java` | Emma | Developed JUnit tests for controller functionality and invalid inputs. |
| `CourseTest.java` | Aneesh | Developed JUnit tests for course operations, queue functionality, and edge cases. |
| `TaskTest.Java` | Matias | Developed JUnit tests for task information, validation, and completion status. |

### GenAI Use

Since Deliverable 4, we have used GenAI to help compare the implementation
with the original specification, make the terminal commands look more nice to make the UI look better, and review the final
deliverable requirements. GenAI was also used to assist
with updating the README and organizing the project reflection.

We are responsible for reviewing the generated content,
verifying its accuracy, and ensuring that it reflects
our actual implementation and contributions.

## Running the Program

Make sure the Java files are in the same folder or package.

Compile our program:

```bash
javac TasklyController.java TasklyView.java Task.java Course.java TasklyDriver.java
```

Run Taskly with the driver: TasklyModelDriver

(In the driver, tasks have to be added and removed manually with the methods in TasklyManager)

```bash
java TasklyDriver
```

Run Taskly with UI:

```bash
java TasklyView
```

The program accepts three main commands:

- `TASK` — Add an assignment.
- `ACTION` — View or remove assignments.

Example task input:

```text
CS_2114 weekly_homework 60
```

The `ACTION` menu allows users to view all tasks for a course, view the next task in a task list sorted by shortest number of minutes per task, view the next task in a task list sorted by longest number of minutes per task or remove the next task.

# To test our program:

## Step 1. Compile all the Test Classes

```bash
javac -cp ".:lib/*" TasklyControllerTest.java TaskTest.java CourseTest.java
```

## Step 2. Run the JUnit Tests:

```bash
java -jar lib/junit-platform-console-standalone-*.jar execute --class-path ".:lib/*" --select-class TasklyControllerTest --select-class TaskTest --select-class CourseTest
```
