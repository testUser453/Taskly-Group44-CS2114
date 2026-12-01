// need to import the actual class from the package.
// import TasklyManager;
import java.util.Scanner;

public class TasklyView {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        TasklyController taskManager = new TasklyController();

        System.out.println("\u001B[35m\u001B[1m");
        System.out.println("========================================");
        System.out.println("          Welcome to Taskly!");
        System.out.println("========================================");
        System.out.println("\u001B[0m");

        boolean run = true;
        while(run){
            System.out.println("\n\u001B[36m\u001B[1mTo input a task, type \u001B[34mTASK\u001B[36m. To do an action, type \u001B[34mACTION\u001B[36m. If you are done interacting with the program, type \u001B[34mEXIT\u001B[0m");
            String command = scanner.nextLine();
            if (!command.equals("TASK") && !command.equals("ACTION") && !command.equals("EXIT")) {
                System.out.println("\u001B[31mInvalid command. Please try again.\u001B[0m");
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
                    System.out.println("\n\u001B[33mPlease input your tasks in the following format:\n'course_name assignment_name num_mins_to_complete'\nExample: '\u001B[34mCS_2114 sunday_lessons 60\u001B[33m'. If you are done adding tasks, type '\u001B[34mdone\u001B[33m':\u001B[0m");
                    String inStr = scanner.nextLine();
                    if(inStr.equals("done")){
                        break;
                    }
                    String[] arr = inStr.split(" ");
                    if(arr.length != 3){
                        System.out.println("\u001B[31mIncorrect number of arguments\u001B[0m");
                        continue;
                    }
                    try {
                        Integer.parseInt(arr[2]);
                    } catch (Exception e){
                        System.out.println("\u001B[31mIncorrect input for number\u001B[0m");
                        continue;
                    }
                    // System.out.println("started adding all the arguments");
                    
                    try {
                        taskManager.addTask(arr[0], arr[1], arr[2]);
                        System.out.println("\u001B[32mTask added!\u001B[0m");
                    }
                    catch (IllegalArgumentException e) {
                        System.out.println("\u001B[31m" + e.getMessage() + "\u001B[0m");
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
                    
                    System.out.println("\n\u001B[36m\u001B[1mOptions:\u001B[0m\n"
                        + "\u001B[33m-To get the next task, type the \u001B[34m'course_name'\u001B[0m\n"
                        + "\u001B[33m-To see all tasks sorted by shortest number of minutes for a course, type \u001B[34m'see sorted shortest'\u001B[0m\n"
                        + "\u001B[33m-To see all tasks sorted by longest number of minutes for a course, type \u001B[34m'see sorted longest'\u001B[0m\n"
                        + "\u001B[33m-To get out of the actions menu, type \u001B[34m'done'\u001B[0m\n");

                    String nL = scanner.nextLine();
                    if(nL.equals("done")){
                        break;
                    }
                    

                    if(nL.equals("see sorted shortest")){
                       System.out.println("\u001B[33mPlease type in course name\u001B[0m");
                       nL = scanner.nextLine();
                       String result = taskManager.getStringFormat(nL, 1);
                       if(result.equals("No tasks available.")){
                            System.out.println("\u001B[31mEither this course does not exist or no task items are in this course\u001B[0m");
                            continue;
                       }
                       System.out.println("\u001B[32m" + result + "\u001B[0m");
                       continue;
                    }
                    
                    if(nL.equals("see sorted longest")){
                       System.out.println("\u001B[33mPlease type in course name\u001B[0m");
                       nL = scanner.nextLine();
                       String result = taskManager.getStringFormat(nL, 2);
                       if(result.equals("No tasks available.")){
                            System.out.println("\u001B[31mEither this course does not exist or no task items are in this course\u001B[0m");
                            continue;
                       }
                       System.out.println("\u001B[32m" + result + "\u001B[0m");
                       continue;
                    }
                    // System.out.println("code comes here 1");
                    String courseName = nL;
                    if(taskManager.getNextTask(courseName).equals("error")){
                        System.out.println("\u001B[31mYou have either completed all tasks for this course, this course does not exist, or this command does not exist\u001B[0m");
                        continue;
                    }
                    
                    int taskToRemove;
                    System.out.println("Here are the possible tasks you can complete:");
                    System.out.println("\u001B[33m1. Next Task in Queue: \u001B[32m" + taskManager.getNextTask(courseName) + "\u001B[0m");
                    System.out.println("\u001B[33m2. Shortest Task in Queue: \u001B[32m" + taskManager.getNextShortestTask(courseName) + "\u001B[0m");
                    System.out.println("\u001B[33m3. Longest Task in Queue: \u001B[32m" + taskManager.getNextLongestTask(courseName) + "\u001B[0m");
                    
                    System.out.println("\n\u001B[33mWhen you are finished with any of the tasks above, type the number of the task you completed. If you want to worry about a different action, click enter\u001B[0m");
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

