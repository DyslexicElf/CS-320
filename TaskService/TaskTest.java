import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TaskTest {

    @Test
    void testValidTaskCreation() {
        String maxId = "1234567890"; // 10 chars
        String maxName = "12345678901234567890"; // 20 chars
        String maxDesc = "12345678901234567890123456789012345678901234567890"; // 50 chars

        Task task = new Task(maxId, maxName, maxDesc);

        assertEquals(maxId, task.getTaskId());
        assertEquals(maxName, task.getName());
        assertEquals(maxDesc, task.getDescription());
    }

    @Test
    void testTaskIdNullOrTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Task(null, "Valid Name", "Valid description"));
        assertThrows(IllegalArgumentException.class, () ->
            new Task("12345678901", "Valid Name", "Valid description"));
    }

    @Test
    void testNameNullOrTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Task("12345", null, "Valid description"));
        assertThrows(IllegalArgumentException.class, () ->
            new Task("12345", "123456789012345678901", "Valid description"));
    }

    @Test
    void testDescriptionNullOrTooLong() {
        String tooLongDesc = "123456789012345678901234567890123456789012345678901"; // 51 chars

        assertThrows(IllegalArgumentException.class, () ->
            new Task("12345", "Valid Name", null));
        assertThrows(IllegalArgumentException.class, () ->
            new Task("12345", "Valid Name", tooLongDesc));
    }

    @Test
    void testSettersValidation() {
        Task task = new Task("12345", "Initial Name", "Initial description");

        task.setName("Updated Name");
        assertEquals("Updated Name", task.getName());

        task.setDescription("Updated description");
        assertEquals("Updated description", task.getDescription());

        assertThrows(IllegalArgumentException.class, () -> task.setName(null));
        assertThrows(IllegalArgumentException.class, () ->
            task.setName("123456789012345678901"));
        assertThrows(IllegalArgumentException.class, () -> task.setDescription(null));
        assertThrows(IllegalArgumentException.class, () ->
            task.setDescription("123456789012345678901234567890123456789012345678901"));
    }
}