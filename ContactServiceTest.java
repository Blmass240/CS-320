
import static org. junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {
	
	private ContactService service;
	
	@BeforeEach
	void setup() {
		service = new ContactService();
	}
	
	@Test
	void testAddContact() {
		Contact contact = new Contact("1", "David", "Smith", "1234567890", "123 Street");
		assertTrue(service.addContact(contact));
		assertEquals(contact, service.getContact("1"));
	}
	
	@Test
	void testAddDuplicateIDThrowsError() {
		Contact contact1 = new Contact("1", "David", "Smith", "1234567890", "123 Street");
		Contact contact2 = new Contact("1", "Sara", "Bean", "0987654321", "570 Ave");
		service.addContact(contact1);
		assertFalse(service.addContact(contact2));
	}
	
	@Test
	void testDeleteContact() {
		Contact contact = new Contact("1", "David", "Smith", "1234567890", "123 Street");
		service.addContact(contact);
		assertTrue(service.deleteContact("1"));
		assertNull(service.getContact("1"));
	}
	
	@Test
	void testDeleteNonexistentContactReturnsFalse() {
		assertFalse(service.deleteContact("999"));
	}
	
	@Test
	void testUpdatedPhone() {
		Contact contact = new Contact("1", "David", "Smith", "1234567890", "123 Street");
		service.addContact(contact);
		
		assertTrue(service.updatePhone("1", "0987654321"));
		assertEquals("0987654321", service.getContact("1").getPhone());
	}
	
	@Test
	void testUpdateFirstName() {
		Contact contact = new Contact("1", "David", "Smith", "1234567890", "123 Street");
		service.addContact(contact);
		
		assertTrue(service.updateFirstName("1", "John"));
		assertEquals("John", service.getContact("1").getFirstName());
	}
	
	@Test
	void testUpdateLastName() {
		Contact contact = new Contact("1", "David", "Smith", "1234567890", "123 Street");
		service.addContact(contact);
		
		assertTrue(service.updateLastName("1", "Johnson"));
		assertEquals("Johnson", service.getContact("1").getLastName());
	}
	
	@Test
	void testUpdateAddress() {
		Contact contact = new Contact("1", "David", "Smith", "1234567890", "123 Street");
		service.addContact(contact);
		
		assertTrue(service.updateAddress("1", "456 Elm St"));
		assertEquals("456 Elm St", service.getContact("1").getAddress());
	}
	
	@Test
	void testUpdateFailsForInvalidID() {
		assertFalse(service.updatePhone("999", "0000000000"));
		assertFalse(service.updateFirstName("999", "John"));
		assertFalse(service.updateLastName("999", "Smith"));
		assertFalse(service.updateAddress("999", "Somewhere"));
	}

}
