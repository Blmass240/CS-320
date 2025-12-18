
import java.util.HashMap;
import java.util.Map;

public class ContactService {
	
	private Map<String, Contact> contacts = new HashMap<>();
	
	public boolean addContact(Contact contact) {
		if (contacts.containsKey(contact.getContactID())) {
			return false;
		}
		contacts.put(contact.getContactID(), contact);
		return true;
	}
	
	public boolean deleteContact(String contactID) {
		if (!contacts.containsKey(contactID)) {
			return false;
		}
		contacts.remove(contactID);
		return true;
	}
	
	public boolean updateFirstName(String contactID, String firstName) {
		Contact contact = contacts.get(contactID);
		if (contact == null) return false;
		contact.setFirstName(firstName);
		return true;
	}
	public boolean updateLastName(String contactID, String lastName) {
		Contact contact = contacts.get(contactID);
		if (contact == null) return false;
		contact.setLastName(lastName);
		return true;
	}
	public boolean updatePhone(String contactID, String phone) {
		Contact contact = contacts.get(contactID);
		if (contact == null) return false;
		contact.setPhone(phone);
		return true;
	}
	public boolean updateAddress(String contactID, String address) {
		Contact contact = contacts.get(contactID);
		if (contact == null) return false;
		contact.setAddress(address);
		return true;
	}
	public Contact getContact(String contactID) {
		return contacts.get(contactID);
	}
}
