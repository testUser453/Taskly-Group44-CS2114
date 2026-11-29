import java.util.LinkedList;
import java.util.Queue;
import java.util.PriorityQueue;
import java.util.Comparator;
// import java.util.EmptyQueueException; for some reason this is also giving me an error

public class Course {
    private Queue<Task> taskQ;
    private PriorityQueue<Task> shortestTimeQ;
    private PriorityQueue<Task> longestTimeQ;
    private String name;
    private Comparator byShortestTime;
    private Comparator byLongestTime;

    public Course(String course_name){
        if (course_name == null || course_name.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be blank.");
        }
        
        // Initialize all the comparators
        byShortestTime = Comparator.comparingInt(Task::getMinsToComplete);
        byLongestTime = Comparator.comparingInt(Task::getMinsToComplete).reversed();

        // Initialize all Queues
        taskQ = new LinkedList<>();
        shortestTimeQ = new PriorityQueue<Task>(byShortestTime);
        longestTimeQ = new PriorityQueue<Task>(byLongestTime);

        // Properly initialize name
        name = course_name.trim();
    }

    public void addTask(Task taskToAdd){
        if (taskToAdd == null) {
            throw new IllegalArgumentException("Task cannot be null.");
        }
        taskQ.add(taskToAdd);
        shortestTimeQ.add(taskToAdd);
        longestTimeQ.add(taskToAdd);
    }

    //THIS CODE DOES NOT THROW EXCEPTIONS EVEN THOUGH IT PROBABLY SHOULD. FOR BAD INPUTS, THIS DEFINITELY NEEDS TO BE FIXED.
    //BUT FOR NOW, if "null" is returned, then no elements exist in the Queue
    public Task removeTask(int val){
        if(taskQ.isEmpty()){
            return null;
        }
        
        Task toBeRemoved = null;
        switch (val) {
            // This is the case where the top most task is on the regular Queue
            case 1:
                toBeRemoved = taskQ.remove();
                break;
            // This is the case where the top most task on shortestTime Queue is removed
            case 2:
                toBeRemoved = shortestTimeQ.remove();
                break;
            // This is the case where the top most task on the longestTime Queue is removed
            case 3:
                toBeRemoved = longestTimeQ.remove();
                break;
            default:
                break;
        }
        if(taskQ.contains(toBeRemoved)){
            // System.out.println("Course.java came here 1");
            taskQ.remove(toBeRemoved);
        }
        
        if(shortestTimeQ.contains(toBeRemoved)){
            // System.out.println("Course.java came here 2");
            shortestTimeQ.remove(toBeRemoved);
        }

        if(longestTimeQ.contains(toBeRemoved)){
            // System.out.println("Course.java came here 3");
            longestTimeQ.remove(toBeRemoved);
        }
        return toBeRemoved;
    }

    public String getName(){
        return name;
    }

    public String getTasks(){
        return taskQ.toString();
    }

    public Task peekNextTask(){
        if(taskQ.isEmpty()){
            // throw new EmptyQueueException(); FOR SOME REASON, THIS IS RETURNING AN ERROR. IDK WHY
            return null;
        }
        return taskQ.peek();
    }

    public Task peekShortestTask(){
        if(shortestTimeQ.isEmpty()){
            // throw new EmptyQueueException(); FOR SOME REASON, THIS IS RETURNING AN ERROR. IDK WHY
            return null;
        }
        return shortestTimeQ.peek();
    }

    public Task peekLongestTask(){
        if(longestTimeQ.isEmpty()){
            return null;
        }
        return longestTimeQ.peek();
    }

    public int getTaskCount(){
        return taskQ.size();
    }

    // A copy keeps the original queue order unchanged when sorting.
    public LinkedList<Task> getTaskList() { 
        return new LinkedList<>(taskQ); 
    }

    public LinkedList<Task> getSortedShortestTaskList() {
        return new LinkedList<>(shortestTimeQ);
    }

    public LinkedList<Task> getSortedLongestTaskList() {
        return new LinkedList<>(longestTimeQ);
    }
    
    public boolean completeTask(String taskName) {
        if (taskName == null || taskName.trim().isEmpty()) { 
            return false; 
        }
        for (Task task : taskQ) {
            if (task.getName().equals(taskName.trim()) && !task.isCompleted()) {
                task.setCompleted(true);
                return true;
            }
        }
        return false;
    }

}
