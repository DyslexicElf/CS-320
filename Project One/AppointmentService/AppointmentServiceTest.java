import static org.junit.jupiter.api.Assertions.*;
import java.util.Calendar;
import java.util.Date;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AppointmentServiceTest {
    private AppointmentService service;
    private Date futureDate;

    @BeforeEach
    void setUp() {
        service = new AppointmentService();
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, 1);
        futureDate = cal.getTime();
    }

    @Test
    void testAddAppointmentSuccess() {
        Appointment appt = new Appointment("A100", futureDate, "Doctor visit");
        service.addAppointment(appt);

        assertNotNull(service.getAppointment("A100"));
        assertEquals("Doctor visit", service.getAppointment("A100").getDescription());
    }

    @Test
    void testAddDuplicateAppointmentIdThrowsException() {
        Appointment appt1 = new Appointment("A100", futureDate, "First appointment");
        Appointment appt2 = new Appointment("A100", futureDate, "Duplicate ID appointment");

        service.addAppointment(appt1);
        assertThrows(IllegalArgumentException.class, () -> service.addAppointment(appt2));
    }

    @Test
    void testAddNullAppointmentThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> service.addAppointment(null));
    }

    @Test
    void testDeleteAppointmentSuccess() {
        Appointment appt = new Appointment("A200", futureDate, "Meeting");
        service.addAppointment(appt);

        service.deleteAppointment("A200");
        assertNull(service.getAppointment("A200"));
    }

    @Test
    void testDeleteNonExistentOrNullAppointmentThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteAppointment("DOES_NOT_EXIST"));
        assertThrows(IllegalArgumentException.class, () -> service.deleteAppointment(null));
    }
}