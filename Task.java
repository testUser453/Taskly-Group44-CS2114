public class Task {
    private String name; // name of task
    private int mins; // number of minutes it takes to complete the task
    private String dueDate; //This field is for the future when we implement a PriorityQueue
    private boolean completed = false; // tracks completion

    
    public Task(String task_name, int num_mins) {
        setName(task_name);
        setMinsToComplete(num_mins);
    }

    public Task(String task_name, int num_mins, String due_date) {
        setName(task_name);
        setMinsToComplete(num_mins);
        setDueDate(due_date);
    }


    public void setName(String task_name){
        if (task_name == null || task_name.trim().isEmpty()) {
            throw new IllegalArgumentException("Task name cannot be blank.");
        }
        name = task_name.trim();
    }

    public String getName(){
        return name;
    }

    public void setMinsToComplete(int num_mins){
        if (num_mins <= 0) {
            throw new IllegalArgumentException("Minutes must be positive.");
        }
        mins = num_mins;
    }

    public int getMinsToComplete(){
        return mins;
    }

    public void setDueDate(String date){
        //need a check or something to make sure that the right for date is given
        // VVV
        if (date == null || date.trim().isEmpty()) {
            dueDate = null; // The original three-argument manager call has no due date.
            return;
        }
        try {
            java.time.format.DateTimeFormatter formatter =
                java.time.format.DateTimeFormatter.ofPattern("MM/dd/uuuu")
                    .withResolverStyle(java.time.format.ResolverStyle.STRICT);
            java.time.LocalDate.parse(date, formatter);
        } catch (java.time.format.DateTimeParseException e) {
            throw new IllegalArgumentException("Date must be a real date in MM/DD/YYYY format.");
        }
        dueDate = date;
    }

    public String getDueDate(){
        return dueDate;
    }

    public String toString(){
        return "Task Name: " + name + ", Total Mins to complete task: " + mins 
            + ", Due Date of task: " + (dueDate == null ? "Not set" : dueDate) + ", Completed: " + completed;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }



}
