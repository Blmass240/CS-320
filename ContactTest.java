
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {

	@Test
	void testValidContactCreation() {
		Contact contact = new Contact ("12345", "David", "Smith", "1234567890", "123 South St");
		assertEquals("12345", contact.getContactID());
		assertEquals("David", contact.getFirstName());
		assertEquals("Smith", contact.getLastName());
		assertEquals("1234567890", contact.getPhone());
		assertEquals("123 South St", contact.getAddress());
		
	}
	
	@Test
	void testInvalidContactID() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact(null, "David", "Smith", "1234567890", "123 South St");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345678901", "David", "Smith", "1234567890", "123 South St");
		});
	}
	@Test
	void testInvalidPhone() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("123", "David", "Smith", "123", "123 South St");
		});
	}
	@Test
	void testSetterWork() {
		Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 South St");
		
		contact.setFirstName("Bob");
		assertEquals("Bob", contact.getFirstName());
		
		contact.setLastName("Smith");
		assertEquals("Smith", contact.getLastName());
		
		contact.setPhone("0987654321");
		assertEquals("0987654321", contact.getPhone());
		
		contact.setAddress("456 North Ave");
		assertEquals("456 North Ave", contact.getAddress());
	}
	
	@Test
	void testInvalidSetters() {
		Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 South St");
		
		assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
		assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
		assertThrows(IllegalArgumentException.class, () -> contact.setPhone("123"));
		assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
	}
}
