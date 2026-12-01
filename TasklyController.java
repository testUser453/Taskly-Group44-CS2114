import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;

public class TasklyController {
    // I don't know what data structure to use
    // private LinkedList<Course> courseList; 
    private HashMap<String, Course> courseMap;

    public TasklyController(){
        // courseList = new LinkedList<>();
        courseMap = new HashMap<>();
    }

    // Changed input to be three parameters
    public void addTask(String courseName, String taskName, String numMins){
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be blank.");
        }
        if (numMins == null) {
            throw new IllegalArgumentException("Minutes must be a number.");
        }
        int mins;
        try {
            mins = Integer.parseInt(numMins);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Minutes must be a number.");
        }
        Task task = new Task(taskName, mins);

        String name = courseName.trim();
        if (!courseMap.containsKey(name)) {
            courseMap.put(name, new Course(name));
        }
        courseMap.get(name).addTask(task);
    }

    // Get the next task
    public String getNextTask(String courseName){
        Course course = courseMap.get(courseName);
        if (course == null || course.peekNextTask() == null) {
            // return "There are no tasks left for this course, or the course doesn't exist";
            return "error";
        }
        return course.peekNextTask().toString();
    }

    public String getNextShortestTask(String courseName){
        Course course = courseMap.get(courseName);
        if (course == null || course.peekShortestTask() == null) {
            // return "There are no tasks left for this course, or the course doesn't exist";
            return "error";
        }
        return course.peekShortestTask().toString();
    }

    public String getNextLongestTask(String courseName){
        Course course = courseMap.get(courseName);
        if (course == null || course.peekLongestTask() == null) {
            // return "There are no tasks left for this course, or the course doesn't exist";
            return "error";
        }
        return course.peekLongestTask().toString();
    }

    // Removes and returns task that was recently removed 
    // this code DOES NOT account for exceptions that could be thrown from Course's removeTask() method
    // this returns null if the courseMap does not contain the course.
    public Task removeTask(String courseName, int style) {
        Course course = courseMap.get(courseName);
        return course == null ? null : course.removeTask(style);
    }

    public String getCourseTaskList(String courseName){
        Course course = courseMap.get(courseName);
        return course == null ? null : course.getTasks();
    }

    // public String getSortedShortestTaskList(String courseName){
    //     return courseMap.get(courseName).getSortedShortestTaskList().toString();
    // }

    // public String getSortedLongestTaskList(String courseName){
    //     return courseMap.get(courseName).getSortedLongestTaskList().toString();
    // }

    public String getCoursesWithTasks(){
        return courseMap.keySet().toString();
    }

    
    public boolean completeTask(String courseName, String taskName) {
        Course course = courseMap.get(courseName);
        return course != null && course.completeTask(taskName);
    }



    // Shows tasks from all courses by date, without changing queue order.
    // public String getSortedTasks() {
    //     ArrayList<Task> tasks = new ArrayList<>();
    //     for (Course course : courseMap.values()) {
    //         tasks.addAll(course.getTaskList());
    //     }
    //     tasks.sort(Comparator.comparing(Task::getDueDate,
    //         Comparator.nullsLast(Comparator.comparing(date ->
    //             java.time.LocalDate.parse(date,
    //                 java.time.format.DateTimeFormatter.ofPattern("MM/dd/uuuu"))))));
    //     if (tasks.isEmpty()) {
    //         return "No tasks available.";
    //     }
    //     StringBuilder result = new StringBuilder();
    //     for (Task task : tasks) {
    //         result.append(task).append("\n");
    //     }
    //     return result.toString();
    // }

    public String getStringFormat(String courseName, int sortStyle) {
        Course course = courseMap.get(courseName);

        if (course == null || course.getTaskCount() == 0) {
            return "No tasks available.";
        }

        // Make a copy of the course's queue
        ArrayList<Task> tasks = null;
        switch (sortStyle){
            case 0:
                tasks = new ArrayList<>(course.getTaskList());
                break;
            case 1:
                // System.out.println("coming here 1");
                tasks = new ArrayList<>(course.getSortedShortestTaskList());
                tasks.sort(Comparator.comparingInt(Task::getMinsToComplete));
                break;
            case 2:
                // System.out.println("coming here 2");
                tasks = new ArrayList<>(course.getSortedLongestTaskList());
                tasks.sort(Comparator.comparingInt(Task::getMinsToComplete).reversed());
                break;
            default:
                throw new IllegalArgumentException("Sort style must be 0, 1, or 2.");
        }

        // Build the result string
        StringBuilder result = new StringBuilder();

        for (Task task : tasks) {
            result.append(task).append("\n");
        }

        return result.toString();

        // String result = "";
        // for(int i = 0; i < tasks.size(); i++){
        //     result = result + tasks.get(i);
        //     if(i != tasks.size() - 1){
        //         result = result + ", ";
        //     }
        // }

        // return result;

        
    }



}
