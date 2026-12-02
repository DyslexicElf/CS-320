import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TaskServiceTest {
    private TaskService service;

    @BeforeEach
    void setUp() {
        service = new TaskService();
    }

    @Test
    void testAddTaskSuccess() {
        Task task = new Task("T100", "Write Unit Tests", "Create JUnit 5 tests for TaskService");
        service.addTask(task);

        assertNotNull(service.getTask("T100"));
        assertEquals("Write Unit Tests", service.getTask("T100").getName());
        assertEquals("Create JUnit 5 tests for TaskService", service.getTask("T100").getDescription());
    }

    @Test
    void testAddDuplicateTaskIdThrowsException() {
        Task task1 = new Task("T100", "First Task", "First description");
        Task task2 = new Task("T100", "Second Task", "Duplicate ID description");

        service.addTask(task1);
        assertThrows(IllegalArgumentException.class, () -> service.addTask(task2));
    }

    @Test
    void testAddNullTaskThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> service.addTask(null));
    }

    @Test
    void testDeleteTaskSuccess() {
        Task task = new Task("T200", "Delete Me", "Task to be deleted");
        service.addTask(task);

        service.deleteTask("T200");
        assertNull(service.getTask("T200"));
    }

    @Test
    void testDeleteNonExistentOrNullTaskThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteTask("MISSING_ID"));
        assertThrows(IllegalArgumentException.class, () -> service.deleteTask(null));
    }

    @Test
    void testUpdateTaskNameSuccess() {
        Task task = new Task("T300", "Old Name", "Original description");
        service.addTask(task);

        service.updateTaskName("T300", "New Name");
        assertEquals("New Name", service.getTask("T300").getName());
    }

    @Test
    void testUpdateTaskNameInvalidThrowsException() {
        Task task = new Task("T300", "Valid Name", "Original description");
        service.addTask(task);

        assertThrows(IllegalArgumentException.class, () -> service.updateTaskName("MISSING_ID", "New Name"));
        assertThrows(IllegalArgumentException.class, () -> service.updateTaskName(null, "New Name"));
        assertThrows(IllegalArgumentException.class, () -> service.updateTaskName("T300", null));
        assertThrows(IllegalArgumentException.class, () ->
            service.updateTaskName("T300", "123456789012345678901"));
    }

    @Test
    void testUpdateTaskDescriptionSuccess() {
        Task task = new Task("T400", "Task Name", "Old description");
        service.addTask(task);

        service.updateTaskDescription("T400", "Updated description");
        assertEquals("Updated description", service.getTask("T400").getDescription());
    }

    @Test
    void testUpdateTaskDescriptionInvalidThrowsException() {
        Task task = new Task("T400", "Task Name", "Valid description");
        service.addTask(task);

        assertThrows(IllegalArgumentException.class, () ->
            service.updateTaskDescription("MISSING_ID", "Updated description"));
        assertThrows(IllegalArgumentException.class, () ->
            service.updateTaskDescription(null, "Updated description"));
        assertThrows(IllegalArgumentException.class, () ->
            service.updateTaskDescription("T400", null));
        assertThrows(IllegalArgumentException.class, () ->
            service.updateTaskDescription("T400", "123456789012345678901234567890123456789012345678901"));
    }
}