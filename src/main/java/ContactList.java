import java.util.ArrayList;

public class ContactList {
    private ArrayList<Person> contacts;

    public ContactList() {
        contacts = new ArrayList<>();
    }

    public ArrayList<Person> getContacts() {
        return contacts;
    }

    public void addContact(Person person) {
        contacts.add(person);
    }

    public void printContacts() {
        for (Person person: contacts) {
            System.out.println(person);
        }
    }

    public void sort(int sortBy) {
        if (sortBy == 0) {
            firstName()
        }
    }

    public ArrayList<Person> firstName() {
        return contacts;
    }

}

