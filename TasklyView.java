// need to import the actual class from the package.
// import TasklyManager;
import java.util.Scanner;

public class TasklyView {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        TasklyController taskManager = new TasklyController();

        System.out.println("Hello! Welcome to Taskly!");
        
        boolean run = true;
        while(run){
            System.out.println("\nTo input a task, type TASK. To do an action, type an ACTION. If you are done interacting with the program, type EXIT");
            String command = scanner.nextLine();
            if (!command.equals("TASK") && !command.equals("ACTION") && !command.equals("EXIT")) {
                System.out.println("Invalid command. Please try again.");
                continue;
            }

            if(command.equals("EXIT")){
                break;
            }

            if(command.equals("TASK")){
                // boolean task = true;
                // while(task)
                boolean task = true;
                while(task){
                    System.out.println("\nPlease input your tasks in the following format:\n'course_name assignment_name num_mins_to_complete'\nExample: 'CS_2114 sunday_lessons 60'. If you are done adding tasks, type 'done':");
                    String inStr = scanner.nextLine();
                    if(inStr.equals("done")){
                        break;
                    }
                    String[] arr = inStr.split(" ");
                    if(arr.length != 3){
                        System.out.println("Incorrect number of arguments");
                        continue;
                    }
                    try {
                        Integer.parseInt(arr[2]);
                    } catch (Exception e){
                        System.out.println("Incorrect input for number");
                        continue;
                    }
                    // System.out.println("started adding all the arguments");
                    
                    try {
                        taskManager.addTask(arr[0], arr[1], arr[2]);
                        System.out.println("Task added!");
                    }
                    catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }

                    // System.out.println("finished adding all arguments");
                    // System.out.println("Task list for element is: " + taskManager.getNextTask(arr[0]));
                }
            }

            if(command.equals("ACTION")){
                // need to peek task for each class
                // need to remove that task when user specifies
                boolean action = true;
                while(action){
                    
                    System.out.println("\nOptions:\n"
                        + "-To get the next task, type the 'course_name'\n"
                        + "-To see all tasks sorted by shortest number of minutes for a course, type 'see sorted shortest'\n"  // consider removing this because you are going to do the following
                        + "-To see all tasks sorted by longest number of minutes for a course, type 'see sorted longest'\n"
                        + "-To get out of the actions menu, type 'done'\n");

                    String nL = scanner.nextLine();
                    if(nL.equals("done")){
                        break;
                    }
                    

                    if(nL.equals("see sorted shortest")){
                       System.out.println("Please type in course name");
                       nL = scanner.nextLine();
                       String result = taskManager.getStringFormat(nL, 1);
                       if(result.equals("No tasks available.")){
                            System.out.println("Either this course does not exist or no task items are in this course");
                            continue;
                       }
                       System.out.println(result);
                       continue;
                    }
                    
                    if(nL.equals("see sorted longest")){
                       System.out.println("Please type in course name");
                       nL = scanner.nextLine();
                       String result = taskManager.getStringFormat(nL, 2);
                       if(result.equals("No tasks available.")){
                            System.out.println("Either this course does not exist or no task items are in this course");
                            continue;
                       }
                       System.out.println(result);
                       continue;
                    }
                    // System.out.println("code comes here 1");
                    String courseName = nL;
                    if(taskManager.getNextTask(courseName).equals("error")){
                        System.out.println("You have either completed all tasks for this course, this course does not exist, or this command does not exist");
                        continue;
                    }
                    
                    int taskToRemove;
                    System.out.println("1. Next Task in Queue: " + taskManager.getNextTask(courseName));
                    System.out.println("2. Shortest Task in Queue: " + taskManager.getNextShortestTask(courseName));
                    System.out.println("3. Longest Task in Queue: " + taskManager.getNextLongestTask(courseName));
                    
                    System.out.println("\nWhen you are finished with any of the tasks above, type the number. If you want to worry about a different action, click enter");
                    nL = scanner.nextLine();
                    if(nL.equals("1")){
                        taskManager.removeTask(courseName, 1);
                        // System.out.println("Shortest List: " + taskManager.getSortedShortestTaskList(courseName));
                        // System.out.println("Longest List: " + taskManager.getSortedLongestTaskList(courseName));
                        // System.out.println("List as is: " + taskManager.getCourseTaskList(courseName));
                        continue;
                    }
                    if(nL.equals("2")){
                        taskManager.removeTask(courseName, 2);
                        // System.out.println("Shortest List: " + taskManager.getSortedShortestTaskList(courseName));
                        // System.out.println("Longest List: " + taskManager.getSortedLongestTaskList(courseName));
                        // System.out.println("List as is: " + taskManager.getCourseTaskList(courseName));
                        continue;
                    }
                    if(nL.equals("3")){
                        taskManager.removeTask(courseName, 3);
                        // System.out.println("Shortest List: " + taskManager.getSortedShortestTaskList(courseName));
                        // System.out.println("Longest List: " + taskManager.getSortedLongestTaskList(courseName));
                        // System.out.println("List as is: " + taskManager.getCourseTaskList(courseName));
                        continue;
                    }
                    if(nL.equals("other")){
                        continue;
                    }
                    continue;
                }
            }   
        }
    }
}
