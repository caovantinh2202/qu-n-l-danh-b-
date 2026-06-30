package controller;

import model.Contact;
import utils.CSVUtils;
import java.util.ArrayList;
import java.util.List;

public class ContactController {
    private List<Contact> contactList;

    public ContactController() {
        this.contactList = new ArrayList<>();
    }

    public List<Contact> getContactList() {
        return contactList;
    }

    public void addContact(Contact contact) {
        contactList.add(contact);
    }

    public Contact findByPhone(String phone) {
        for (Contact c : contactList) {
            if (c.getPhoneNumber().equals(phone)) {
                return c;
            }
        }
        return null;
    }

    public void updateContact(String phone, Contact updatedContact) {
        Contact oldContact = findByPhone(phone);
        if (oldContact != null) {
            oldContact.setGroup(updatedContact.getGroup());
            oldContact.setFullName(updatedContact.getFullName());
            oldContact.setGender(updatedContact.getGender());
            oldContact.setAddress(updatedContact.getAddress());
            oldContact.setDateOfBirth(updatedContact.getDateOfBirth());
            oldContact.setEmail(updatedContact.getEmail());
        }
    }

    public void deleteContact(String phone) {
        Contact contact = findByPhone(phone);
        if (contact != null) {
            contactList.remove(contact);
        }
    }

    public List<Contact> searchContacts(String keyword) {
        List<Contact> result = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();
        for (Contact c : contactList) {
            if (c.getPhoneNumber().contains(keyword) || c.getFullName().toLowerCase().contains(lowerKeyword)) {
                result.add(c);
            }
        }
        return result;
    }

    public void saveToFile() {
        CSVUtils.writeToFile(contactList);
    }

    public void loadFromFile() {
        contactList = CSVUtils.readFromFile();
    }
}