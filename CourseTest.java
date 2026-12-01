import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import java.util.LinkedList;

public class CourseTest {

    private Course course;
    private Task task1;
    private Task task2;

    @Before
    public void setUp() {
        course = new Course("CS_2114");
        task1 = new Task("Homework", 60);
        task2 = new Task("Quiz", 30);
    }

    // -------------------------
    // Constructor & getName() tests
    // -------------------------

    @Test
    public void testConstructorValid() {
        assertEquals("CS_2114", course.getName());
        assertEquals(0, course.getTaskCount());
    }

    @Test
    public void testConstructorTrimsName() {
        Course trimmed = new Course("   MATH_1225   ");

        assertEquals("MATH_1225", trimmed.getName());
    }

    @Test
    public void testConstructorNullName() {
        try {
            new Course(null);
            fail("Expected IllegalArgumentException");
        }
        catch (IllegalArgumentException e) {
            // Expected
        }
    }

    @Test
    public void testConstructorEmptyName() {
        try {
            new Course("");
            fail("Expected IllegalArgumentException");
        }
        catch (IllegalArgumentException e) {
            // Expected
        }
    }

    @Test
    public void testConstructorBlankName() {
        try {
            new Course("   ");
            fail("Expected IllegalArgumentException");
        }
        catch (IllegalArgumentException e) {
            // Expected
        }
    }

    // -------------------------
    // addTask() & getTaskCount() tests
    // -------------------------

    @Test
    public void testAddTask() {
        course.addTask(task1);

        assertEquals(1, course.getTaskCount());
        assertEquals(task1, course.peekNextTask());
    }

    @Test
    public void testAddMultipleTasks() {
        course.addTask(task1);
        course.addTask(task2);

        assertEquals(2, course.getTaskCount());
        assertEquals(task1, course.peekNextTask());
    }

    @Test
    public void testAddTaskNull() {
        try {
            course.addTask(null);
            fail("Expected IllegalArgumentException");
        }
        catch (IllegalArgumentException e) {
            // Expected
        }
    }

    // -------------------------
    // peekNextTask() tests
    // -------------------------

    @Test
    public void testPeekNextTask() {
        course.addTask(task1);
        course.addTask(task2);

        assertEquals(task1, course.peekNextTask());
        assertEquals(2, course.getTaskCount());
    }

    @Test
    public void testPeekNextTaskEmpty() {
        assertNull(course.peekNextTask());
    }

    // -------------------------
    // removeTask() tests
    // -------------------------

    @Test
    public void testRemoveTask() {
        course.addTask(task1);
        course.addTask(task2);

        assertEquals(task1, course.removeTask(1));
        assertEquals(1, course.getTaskCount());
        assertEquals(task2, course.removeTask(1));
        assertEquals(0, course.getTaskCount());
    }

    @Test
    public void testRemoveTaskEmpty() {
        assertNull(course.removeTask(1));
        assertNull(course.removeTask(2));
        assertNull(course.removeTask(3));
    }

    @Test
    public void testRemoveShortestTask() {
        course.addTask(task1);
        course.addTask(task2);

        assertEquals(task2, course.removeTask(2));
        assertEquals(1, course.getTaskCount());
        // Removed from every queue, not just the shortest-time one
        assertEquals(task1, course.peekNextTask());
        assertEquals(task1, course.peekShortestTask());
        assertEquals(task1, course.peekLongestTask());
    }

    @Test
    public void testRemoveLongestTask() {
        course.addTask(task1);
        course.addTask(task2);

        assertEquals(task1, course.removeTask(3));
        assertEquals(1, course.getTaskCount());
        // Removed from every queue, not just the longest-time one
        assertEquals(task2, course.peekNextTask());
        assertEquals(task2, course.peekShortestTask());
        assertEquals(task2, course.peekLongestTask());
    }

    @Test
    public void testRemoveTaskInvalidChoice() {
        course.addTask(task1);
        course.addTask(task2);

        assertNull(course.removeTask(0));
        assertNull(course.removeTask(4));
        assertEquals(2, course.getTaskCount());
        assertEquals(task1, course.peekNextTask());
    }

    // -------------------------
    // peekShortestTask() & peekLongestTask() tests
    // -------------------------

    @Test
    public void testPeekShortestTask() {
        course.addTask(task1);
        course.addTask(task2);

        assertEquals(task2, course.peekShortestTask());
        assertEquals(2, course.getTaskCount());
    }

    @Test
    public void testPeekLongestTask() {
        course.addTask(task2);
        course.addTask(task1);

        assertEquals(task1, course.peekLongestTask());
        assertEquals(2, course.getTaskCount());
    }

    @Test
    public void testPeekShortestAndLongestEmpty() {
        assertNull(course.peekShortestTask());
        assertNull(course.peekLongestTask());
    }

    @Test
    public void testPeeksDoNotChangeFifoOrder() {
        course.addTask(task1);
        course.addTask(task2);
        course.peekShortestTask();
        course.peekLongestTask();

        assertEquals(task1, course.peekNextTask());
    }

    // -------------------------
    // getSortedShortestTaskList() & getSortedLongestTaskList() tests
    // -------------------------

    /** Adds tasks out of order: 30, 10, 50, 20, 40 minutes. */
    private void addFiveUnsortedTasks() {
        int[] mins = {30, 10, 50, 20, 40};
        for (int m : mins) {
            course.addTask(new Task("Task" + m, m));
        }
    }

    private String minutesOf(LinkedList<Task> list) {
        StringBuilder sb = new StringBuilder();
        for (Task t : list) {
            sb.append(t.getMinsToComplete()).append(" ");
        }
        return sb.toString().trim();
    }

    @Test
    public void testGetSortedShortestTaskList() {
        addFiveUnsortedTasks();

        assertEquals("10 20 30 40 50", minutesOf(course.getSortedShortestTaskList()));
    }

    @Test
    public void testGetSortedLongestTaskList() {
        addFiveUnsortedTasks();

        assertEquals("50 40 30 20 10", minutesOf(course.getSortedLongestTaskList()));
    }

    @Test
    public void testGetSortedListsEmpty() {
        assertEquals(0, course.getSortedShortestTaskList().size());
        assertEquals(0, course.getSortedLongestTaskList().size());
    }

    @Test
    public void testGetSortedListsDoNotChangeQueues() {
        course.addTask(task1);
        course.addTask(task2);

        course.getSortedShortestTaskList().clear();
        course.getSortedLongestTaskList().clear();

        assertEquals(2, course.getTaskCount());
        assertEquals(task1, course.peekNextTask());
        assertEquals(task2, course.peekShortestTask());
        assertEquals(task1, course.peekLongestTask());
    }

    // -------------------------
    // getTasks() & getTaskList() tests
    // -------------------------

    @Test
    public void testGetTasksEmpty() {
        assertEquals("[]", course.getTasks());
    }

    @Test
    public void testGetTasks() {
        course.addTask(task1);
        course.addTask(task2);

        String tasks = course.getTasks();

        assertTrue(tasks.contains("Homework"));
        assertTrue(tasks.contains("Quiz"));
    }

    @Test
    public void testGetTaskListReturnsCopy() {
        course.addTask(task1);
        course.addTask(task2);

        LinkedList<Task> copy = course.getTaskList();
        assertEquals(2, copy.size());

        copy.clear();
        assertEquals(2, course.getTaskCount());
    }

    // -------------------------
    // completeTask() tests
    // -------------------------

    @Test
    public void testCompleteTask() {
        course.addTask(task1);

        assertTrue(course.completeTask("Homework"));
        assertTrue(task1.isCompleted());
    }

    @Test
    public void testCompleteTaskTrimsName() {
        course.addTask(task1);

        assertTrue(course.completeTask("   Homework   "));
        assertTrue(task1.isCompleted());
    }

    @Test
    public void testCompleteTaskAlreadyCompleted() {
        course.addTask(task1);
        course.completeTask("Homework");

        assertFalse(course.completeTask("Homework"));
    }

    @Test
    public void testCompleteTaskDuplicateNames() {
        Task duplicate = new Task("Homework", 30);
        course.addTask(task1);
        course.addTask(duplicate);

        assertTrue(course.completeTask("Homework"));
        assertTrue(task1.isCompleted());
        assertFalse(duplicate.isCompleted());

        assertTrue(course.completeTask("Homework"));
        assertTrue(duplicate.isCompleted());

        assertFalse(course.completeTask("Homework"));
    }

    @Test
    public void testCompleteTaskNull() {
        course.addTask(task1);

        assertFalse(course.completeTask(null));
    }

    @Test
    public void testCompleteTaskBlank() {
        course.addTask(task1);

        assertFalse(course.completeTask("   "));
    }

    @Test
    public void testCompleteTaskNonexistent() {
        course.addTask(task1);

        assertFalse(course.completeTask("Project"));
    }
}
