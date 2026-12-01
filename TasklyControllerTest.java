
import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class TasklyControllerTest {

    private TasklyController controller;

    @Before
    public void setUp() {
        controller = new TasklyController();
    }

    // -------------------------
    // addTask() tests
    // -------------------------

    @Test
    public void testAddTask() {
        controller.addTask("CS_2114", "Homework", "60");

        assertNotEquals("error", controller.getNextTask("CS_2114"));
    }

    @Test
    public void testAddTaskNullCourse() {
        try {
            controller.addTask(null, "Homework", "60");
            fail("Expected IllegalArgumentException");
        }
        catch (IllegalArgumentException e) {
            // Expected
        }
    }

    @Test
    public void testAddTaskBlankCourse() {
        try {
            controller.addTask("   ", "Homework", "60");
            fail("Expected IllegalArgumentException");
        }
        catch (IllegalArgumentException e) {
            // Expected
        }
    }

    @Test
    public void testAddTaskInvalidMinutes() {
        try {
            controller.addTask("CS_2114", "Homework", "abc");
            fail("Expected IllegalArgumentException");
        }
        catch (IllegalArgumentException e) {
            // Expected
        }
    }

    @Test
    public void testAddTaskNullMinutes() {
        try {
            controller.addTask("CS_2114", "Homework", null);
            fail("Expected IllegalArgumentException");
        }
        catch (IllegalArgumentException e) {
            // Expected
        }
    }

    // -------------------------
    // getNextTask() tests
    // -------------------------

    @Test
    public void testGetNextTask() {
        controller.addTask("CS_2114", "Homework", "60");

        assertNotEquals("error", controller.getNextTask("CS_2114"));
    }

    @Test
    public void testGetNextTaskNonexistentCourse() {
        assertEquals("error", controller.getNextTask("MATH_1225"));
    }

    @Test
    public void testGetNextTaskEmptyCourse() {
        controller.addTask("CS_2114", "Homework", "60");
        controller.removeTask("CS_2114", 1);

        assertEquals("error", controller.getNextTask("CS_2114"));
    }

    // -------------------------
    // getNextShortestTask() & getNextLongestTask() tests
    // -------------------------

    @Test
    public void testGetNextShortestTask() {
        controller.addTask("CS_2114", "Homework", "60");
        controller.addTask("CS_2114", "Quiz", "30");

        assertTrue(controller.getNextShortestTask("CS_2114").contains("Quiz"));
    }

    @Test
    public void testGetNextLongestTask() {
        controller.addTask("CS_2114", "Quiz", "30");
        controller.addTask("CS_2114", "Homework", "60");

        assertTrue(controller.getNextLongestTask("CS_2114").contains("Homework"));
    }

    @Test
    public void testGetNextShortestAndLongestNonexistentCourse() {
        assertEquals("error", controller.getNextShortestTask("MATH_1225"));
        assertEquals("error", controller.getNextLongestTask("MATH_1225"));
    }

    @Test
    public void testGetNextShortestAndLongestEmptyCourse() {
        controller.addTask("CS_2114", "Homework", "60");
        controller.removeTask("CS_2114", 1);

        assertEquals("error", controller.getNextShortestTask("CS_2114"));
        assertEquals("error", controller.getNextLongestTask("CS_2114"));
    }

    // -------------------------
    // removeTask() tests
    // -------------------------

    @Test
    public void testRemoveTask() {
        controller.addTask("CS_2114", "Homework", "60");

        Task removed = controller.removeTask("CS_2114", 1);

        assertNotNull(removed);
        assertEquals("error", controller.getNextTask("CS_2114"));
    }

    @Test
    public void testRemoveTaskOldestFirst() {
        controller.addTask("CS_2114", "Homework", "60");
        controller.addTask("CS_2114", "Quiz", "30");

        assertEquals("Homework", controller.removeTask("CS_2114", 1).getName());
        assertTrue(controller.getNextTask("CS_2114").contains("Quiz"));
    }

    @Test
    public void testRemoveTaskShortestFirst() {
        controller.addTask("CS_2114", "Homework", "60");
        controller.addTask("CS_2114", "Quiz", "30");

        assertEquals("Quiz", controller.removeTask("CS_2114", 2).getName());
        assertTrue(controller.getNextTask("CS_2114").contains("Homework"));
    }

    @Test
    public void testRemoveTaskLongestFirst() {
        controller.addTask("CS_2114", "Quiz", "30");
        controller.addTask("CS_2114", "Homework", "60");

        assertEquals("Homework", controller.removeTask("CS_2114", 3).getName());
        assertTrue(controller.getNextTask("CS_2114").contains("Quiz"));
    }

    @Test
    public void testRemoveTaskNonexistentCourse() {
        assertNull(controller.removeTask("MATH_1225", 1));
    }

    @Test
    public void testRemoveTaskEmptyCourse() {
        controller.addTask("CS_2114", "Homework", "60");
        controller.removeTask("CS_2114", 1);

        assertNull(controller.removeTask("CS_2114", 1));
    }

    @Test
    public void testRemoveTaskInvalidStyle() {
        controller.addTask("CS_2114", "Homework", "60");

        assertNull(controller.removeTask("CS_2114", 7));
        assertNotEquals("error", controller.getNextTask("CS_2114"));
    }

    // -------------------------
    // getCourseTaskList() tests
    // -------------------------

    @Test
    public void testGetCourseTaskList() {
        controller.addTask("CS_2114", "Homework", "60");

        assertNotNull(controller.getCourseTaskList("CS_2114"));
    }

    @Test
    public void testGetCourseTaskListNonexistentCourse() {
        assertNull(controller.getCourseTaskList("MATH_1225"));
    }

    // -------------------------
    // getCoursesWithTasks() tests
    // -------------------------

    @Test
    public void testGetCoursesWithTasks() {
        controller.addTask("CS_2114", "Homework", "60");
        controller.addTask("MATH_1225", "Quiz", "30");

        String courses = controller.getCoursesWithTasks();

        assertTrue(courses.contains("CS_2114"));
        assertTrue(courses.contains("MATH_1225"));
    }

    @Test
    public void testGetCoursesWithTasksEmpty() {
        assertEquals("[]", controller.getCoursesWithTasks());
    }

    // -------------------------
    // completeTask() tests
    // -------------------------

    @Test
    public void testCompleteTask() {
        controller.addTask("CS_2114", "Homework", "60");

        assertTrue(controller.completeTask("CS_2114", "Homework"));
    }

    @Test
    public void testCompleteTaskNonexistentCourse() {
        assertFalse(controller.completeTask("MATH_1225", "Homework"));
    }

    @Test
    public void testCompleteTaskNonexistentTask() {
        controller.addTask("CS_2114", "Homework", "60");

        assertFalse(controller.completeTask("CS_2114", "Quiz"));
    }

    // -------------------------
    // getStringFormat() tests
    // -------------------------

    /** Adds tasks out of order: Medium (30), Short (10), Long (50). */
    private void addThreeUnsortedTasks() {
        controller.addTask("CS_2114", "Medium", "30");
        controller.addTask("CS_2114", "Short", "10");
        controller.addTask("CS_2114", "Long", "50");
    }

    /** True if a appears before b, and b before c, in text. */
    private boolean inOrder(String text, String a, String b, String c) {
        int ia = text.indexOf(a);
        int ib = text.indexOf(b);
        int ic = text.indexOf(c);
        return ia >= 0 && ia < ib && ib < ic;
    }

    @Test
    public void testGetStringFormatOrderAdded() {
        addThreeUnsortedTasks();

        String result = controller.getStringFormat("CS_2114", 0);

        assertTrue(inOrder(result, "Medium", "Short", "Long"));
    }

    @Test
    public void testGetStringFormatShortestFirst() {
        addThreeUnsortedTasks();

        String result = controller.getStringFormat("CS_2114", 1);

        assertTrue(inOrder(result, "Short", "Medium", "Long"));
    }

    @Test
    public void testGetStringFormatLongestFirst() {
        addThreeUnsortedTasks();

        String result = controller.getStringFormat("CS_2114", 2);

        assertTrue(inOrder(result, "Long", "Medium", "Short"));
    }

    @Test
    public void testGetStringFormatOneTaskPerLine() {
        addThreeUnsortedTasks();

        String result = controller.getStringFormat("CS_2114", 0);

        assertEquals(3, result.split("\n").length);
    }

    @Test
    public void testGetStringFormatDoesNotChangeQueue() {
        addThreeUnsortedTasks();
        controller.getStringFormat("CS_2114", 1);
        controller.getStringFormat("CS_2114", 2);

        assertTrue(controller.getNextTask("CS_2114").contains("Medium"));
    }

    @Test
    public void testGetStringFormatInvalidStyle() {
        addThreeUnsortedTasks();

        try {
            controller.getStringFormat("CS_2114", 5);
            fail("Expected IllegalArgumentException");
        }
        catch (IllegalArgumentException e) {
            // Expected
        }
        try {
            controller.getStringFormat("CS_2114", -1);
            fail("Expected IllegalArgumentException");
        }
        catch (IllegalArgumentException e) {
            // Expected
        }
    }

    @Test
    public void testGetStringFormatNonexistentCourse() {
        assertEquals("No tasks available.", controller.getStringFormat("MATH_1225", 0));
    }

    @Test
    public void testGetStringFormatEmptyCourse() {
        controller.addTask("CS_2114", "Homework", "60");
        controller.removeTask("CS_2114", 1);

        assertEquals("No tasks available.", controller.getStringFormat("CS_2114", 0));
    }
}
