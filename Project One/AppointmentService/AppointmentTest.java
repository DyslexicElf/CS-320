import static org.junit.jupiter.api.Assertions.*;
import java.util.Calendar;
import java.util.Date;
import org.junit.jupiter.api.Test;

public class AppointmentTest {

    private Date getFutureDate() {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, 1);
        return cal.getTime();
    }

    private Date getPastDate() {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, -1);
        return cal.getTime();
    }

    @Test
    void testValidAppointmentCreation() {
        Date futureDate = getFutureDate();
        Appointment appt = new Appointment("1234567890", futureDate, "Routine dental checkup");

        assertEquals("1234567890", appt.getAppointmentId());
        assertEquals(futureDate, appt.getAppointmentDate());
        assertEquals("Routine dental checkup", appt.getDescription());
    }

    @Test
    void testAppointmentIdNullOrTooLong() {
        Date futureDate = getFutureDate();
        assertThrows(IllegalArgumentException.class, () ->
            new Appointment(null, futureDate, "Valid description"));
        assertThrows(IllegalArgumentException.class, () ->
            new Appointment("12345678901", futureDate, "Valid description"));
    }

    @Test
    void testAppointmentDateNullOrInPast() {
        Date pastDate = getPastDate();
        assertThrows(IllegalArgumentException.class, () ->
            new Appointment("12345", null, "Valid description"));
        assertThrows(IllegalArgumentException.class, () ->
            new Appointment("12345", pastDate, "Valid description"));
    }

    @Test
    void testDescriptionNullOrTooLong() {
        Date futureDate = getFutureDate();
        String longDesc = "This description is definitely longer than fifty characters in total.";

        assertThrows(IllegalArgumentException.class, () ->
            new Appointment("12345", futureDate, null));
        assertThrows(IllegalArgumentException.class, () ->
            new Appointment("12345", futureDate, longDesc));
    }

    @Test
    void testSettersValidation() {
        Appointment appt = new Appointment("12345", getFutureDate(), "Initial description");

        Date newFutureDate = getFutureDate();
        appt.setAppointmentDate(newFutureDate);
        assertEquals(newFutureDate, appt.getAppointmentDate());

        appt.setDescription("Updated description");
        assertEquals("Updated description", appt.getDescription());

        assertThrows(IllegalArgumentException.class, () -> appt.setAppointmentDate(null));
        assertThrows(IllegalArgumentException.class, () -> appt.setAppointmentDate(getPastDate()));
        assertThrows(IllegalArgumentException.class, () -> appt.setDescription(null));
        assertThrows(IllegalArgumentException.class, () ->
            appt.setDescription("123456789012345678901234567890123456789012345678901"));
    }
}