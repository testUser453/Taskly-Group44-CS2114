# Project 3 - Taskly Individual Reflection
Emma Hartman | Group 44

Throughout the development of Taskly, our group made several changes to our original specification. We originally planned to create our own linked queue, but we decided to use Java's built-in LinkedList instead so we could focus more on the functionality of our program. We also switched from an ArrayList to a HashMap to make it easier to access courses by their names. Another change was replacing TasklyManager with TasklyController while keeping the overall MVC structure. Although our implementation changed, our main goal of creating a task manager for students remained the same.

During Week 10, I understood separation of concerns as dividing a program into different classes based on their responsibilities. After working on Taskly, I realized that it also means making sure each class can perform its responsibilities without unnecessarily depending on other classes. Keeping the model and view separate was especially helpful when writing JUnit tests because we could test Task and Course without having to run the entire user interface.

Our D4 change feature allowed users to mark assignments as completed. Adding this feature revealed that even a seemingly simple change could affect multiple classes. We needed to store the completion status in Task, find and update the assignment in Course, connect the functionality through TasklyController, and provide an option in TasklyView. If I were to restart the project, I would plan for completion tracking earlier and establish clearer method responsibilities before beginning implementation.

MVC sometimes felt like extra work because simple user actions required methods in multiple classes. However, keeping those responsibilities separate made it easier to identify where errors were occurring. We handled some of the unnecessary complexity by consolidating the controller functionality into TasklyController and using Java's existing data structures.

Throughout Taskly, my approach to using GenAI became more focused on reviewing and improving existing work. During the specification, I used it to check whether I had missed any important bad inputs or edge cases. During development, I used it to help troubleshoot compilation issues, review the controller, and identify additional test cases. I learned that AI is more helpful when I provide specific questions and existing code rather than asking it to generate an entire solution.

My GenAI usage across the three project has changed slightly. I went from using it to edit my code and README filed to debug and check to see if I met all of the project requirements to helping it write me the code and making sure that everything compiles whenever I got stuck. 

Overall, this project helped me better understand how separate classes work together, why testing is important, and how software designs can change throughout development.
