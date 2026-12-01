# Project 3 - Taskly Individual Reflection
Matias Kefale | Group 44

## My Contributions

In the specification, I worked on the system design. I defined the architecture Taskly implemented, including the class map and data & state for each(the fields, their types. This included approaching the problem of how the task queues would live inside Course objects, which would live inside the manager). Along with method signatures for our code, Emma and I wrote the Revised Scope by comparing our scope and spec. During development, I worked on Course and Task testing and on fixing bugs. I updated testing courses when we implemented new features, and made slight changes to the Course, TasklyController, and TasklyControllerTest so that all 86 tests would pass accordingly.

## Reflection

Our final program changed a lot from our original ideas for Tackle’s architecture. In the final version, we used Java's `LinkedList` as our queue, a `HashMap<String, Course>` in TasklyController so courses could be looked up by name, and a String for the due date. We also added two PriorityQueues to each course so users could pull the shortest or longest task. These changes made the program easier to build, but some had costs I did not expect. Storing the due date as a String meant dates could not be sorted directly, because "12/01/2026" comes after "01/15/2027" alphabetically, which is part of why sorting by due date is still unfinished.

MVC felt like overhead when a small change spread across several files. When `removeTask()` changed to take a sort style, TasklyControllerTest stopped compiling, and CourseTest still called the old version of the method. All three of our test files had fallen behind the code they were testing. We handled this by running the whole test suite together before pushing, so a change in one class shows up immediately in the tests for every class that depends on it.

My approach to GenAI shifted across the three projects. In our spec, I was mostly using GenAI as an advisor, asking for possible problems I missed in the system design. In the code itself, I used Claude as a debugging and testing partner. It helped me check our JUnit tests worked accordingly, and explained why copying a PriorityQueue does not produce sorted order. I reviewed each change, ran the full test suite to check the fixes, and our README's GenAI section records this. I learned that AI is most useful when I give it real code and a specific question, and that I still need to check its work, especially that tests actually run and fail when they should.

Overall, this project showed me that a good design is not just a diagram made at the start. It is something you keep checking against the code, and tests are the most reliable way to find out when the two have drifted apart. This will most definitely be a lesson I can take and apply to future projects I work on and extracurricular endeavors like internships and professional life.
