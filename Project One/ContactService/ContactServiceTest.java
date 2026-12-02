import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {
    private ContactService service;

    @BeforeEach
    void setUp() {
        service = new ContactService();
    }

    @Test
    void testAddContactSuccess() {
        Contact contact = new Contact("C100", "Jane", "Doe", "6035551234", "123 Elm St");
        service.addContact(contact);

        assertNotNull(service.getContact("C100"));
        assertEquals("Jane", service.getContact("C100").getFirstName());
    }

    @Test
    void testAddDuplicateOrNullContactThrowsException() {
        Contact contact1 = new Contact("C100", "Jane", "Doe", "6035551234", "123 Elm St");
        Contact contact2 = new Contact("C100", "John", "Smith", "6035559999", "456 Oak St");

        service.addContact(contact1);
        assertThrows(IllegalArgumentException.class, () -> service.addContact(contact2));
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    @Test
    void testDeleteContactSuccess() {
        Contact contact = new Contact("C200", "Jane", "Doe", "6035551234", "123 Elm St");
        service.addContact(contact);

        service.deleteContact("C200");
        assertNull(service.getContact("C200"));
    }

    @Test
    void testDeleteMissingOrNullContactThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("MISSING"));
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact(null));
    }

    @Test
    void testUpdateContactFieldsSuccess() {
        Contact contact = new Contact("C300", "Jane", "Doe", "6035551234", "123 Elm St");
        service.addContact(contact);

        service.updateFirstName("C300", "Alex");
        service.updateLastName("C300", "Smith");
        service.updatePhoneNumber("C300", "6035559876");
        service.updateAddress("C300", "789 Pine Rd");

        Contact updated = service.getContact("C300");
        assertEquals("Alex", updated.getFirstName());
        assertEquals("Smith", updated.getLastName());
        assertEquals("6035559876", updated.getPhone());
        assertEquals("789 Pine Rd", updated.getAddress());
    }

    @Test
    void testUpdateInvalidContactOrFieldThrowsException() {
        Contact contact = new Contact("C300", "Jane", "Doe", "6035551234", "123 Elm St");
        service.addContact(contact);

        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("MISSING", "Alex"));
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName(null, "Alex"));
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("C300", null));

        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("MISSING", "Smith"));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName(null, "Smith"));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("C300", null));

        assertThrows(IllegalArgumentException.class, () -> service.updatePhoneNumber("MISSING", "6035559876"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhoneNumber(null, "6035559876"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhoneNumber("C300", "12345"));

        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("MISSING", "789 Pine Rd"));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress(null, "789 Pine Rd"));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("C300", null));
    }
}