import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {

    @Test
    void testValidContactCreation() {
        Contact contact = new Contact(
            "1234567890",
            "FirstName1",
            "LastName10",
            "6035551234",
            "123 Main Street, Nashua NH 030"
        );

        assertEquals("1234567890", contact.getContactId());
        assertEquals("FirstName1", contact.getFirstName());
        assertEquals("LastName10", contact.getLastName());
        assertEquals("6035551234", contact.getPhone());
        assertEquals("123 Main Street, Nashua NH 030", contact.getAddress());
    }

    @Test
    void testContactIdNullOrTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact(null, "Jane", "Doe", "6035551234", "123 Elm St"));
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345678901", "Jane", "Doe", "6035551234", "123 Elm St"));
    }

    @Test
    void testFirstNameNullOrTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("C100", null, "Doe", "6035551234", "123 Elm St"));
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("C100", "12345678901", "Doe", "6035551234", "123 Elm St"));
    }

    @Test
    void testLastNameNullOrTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("C100", "Jane", null, "6035551234", "123 Elm St"));
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("C100", "Jane", "12345678901", "6035551234", "123 Elm St"));
    }

    @Test
    void testPhoneInvalid() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("C100", "Jane", "Doe", null, "123 Elm St"));
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("C100", "Jane", "Doe", "603555123", "123 Elm St")); // 9 digits
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("C100", "Jane", "Doe", "60355512345", "123 Elm St")); // 11 digits
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("C100", "Jane", "Doe", "603555abcd", "123 Elm St")); // non-digits
    }

    @Test
    void testAddressNullOrTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("C100", "Jane", "Doe", "6035551234", null));
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("C100", "Jane", "Doe", "6035551234", "1234567890123456789012345678901")); // 31 chars
    }

    @Test
    void testSettersValidation() {
        Contact contact = new Contact("C100", "Jane", "Doe", "6035551234", "123 Elm St");

        contact.setFirstName("Alex");
        assertEquals("Alex", contact.getFirstName());

        contact.setLastName("Smith");
        assertEquals("Smith", contact.getLastName());

        contact.setPhone("6035559876");
        assertEquals("6035559876", contact.getPhone());

        contact.setAddress("456 Oak Ave");
        assertEquals("456 Oak Ave", contact.getAddress());

        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("12345678901"));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("12345678901"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("12345"));
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
        assertThrows(IllegalArgumentException.class, () ->
            contact.setAddress("1234567890123456789012345678901"));
    }
}