import java.util.ArrayList;
import java.util.Scanner;


public class ContactList {
    Scanner scanner = new Scanner(System.in);
    private ArrayList<Person> contacts;

    public ContactList() {
        contacts = new ArrayList<>();
    }

    public void run() {
        int choice = -1;
        System.out.println("Welcome to your Contacts List");
        while (choice != 0) {
            printMenu();

            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                addPerson();
            }
            else if (choice == 2) {
                sort(0);
                printContacts();
            }
            else if (choice == 3) {
                sort(1);
                printContacts();
            }
            else if (choice == 4) {
                sort(2);
                printContacts();
            }
            else if (choice == 5) {
                listStudents();
            }
            else if (choice == 6) {
                searchFirstName();
            }
            else if (choice == 7) {
                searchLastName();
            }
            else if (choice == 8) {
                searchPhoneNumber();
            }
            else if (choice == 0){
                System.out.println("Goodbye");
            }
        }
    }

    private void printMenu() {
        System.out.println("Please pick from the following menu options \n");
        System.out.println("Menu: ");
        System.out.println("\n1. Add Person");
        System.out.println("2. List All Contacts By First Name");
        System.out.println("3. List All Contacts By Last Name");
        System.out.println("4. List All Contacts By Phone Number");
        System.out.println("5. List All Students");
        System.out.println("6. Search by First Name");
        System.out.println("7. Search by Last Name");
        System.out.println("8. Search by Phone Number");
        System.out.println("0. Exit");
    }

    public ArrayList<Person> getContacts() {
        return contacts;
    }

    public void addContact(Person person) {
        contacts.add(person);
    }

    public void addPerson() {
        System.out.print("Select a type of contact to add: \n 1. Student \n 2. Emperor ");
        int type = scanner.nextInt();
        scanner.nextLine();

        System.out.print("First name: ");
        String firstName = scanner.nextLine();
        System.out.print("Last name: ");
        String lastName = scanner.nextLine();
        System.out.print("Phone number: ");
        String phoneNumber = scanner.nextLine();

        if (type == 1) {
            System.out.print("Grade: ");
            int grade = scanner.nextInt();
            scanner.nextLine();
            addContact(new Student(firstName, lastName, phoneNumber, grade));
        }
        else{
            System.out.print("Empire: ");
            String empire = scanner.nextLine();
            System.out.print("Was this emperor BCE? (true/false): ");
            boolean bce = scanner.nextBoolean();
            scanner.nextLine();
            addContact(new Emperor(firstName, lastName, phoneNumber, empire, bce));
        }
    }

    public void printContacts() {
        for (Person person: contacts) {
            System.out.println(person);
        }
    }

    public void sort(int sortBy) {
        for (int i=0; i<contacts.size()-1; i++) {
            for (int j=0; j<contacts.size() - i - 1; j++){

                Person p1 = contacts.get(j);
                Person p2 = contacts.get(j+1);

                int comparison = 0;

                switch(sortBy) {
                    case 0:
                        comparison = p1.getFirstName().compareTo(p2.getFirstName());
                        break;
                    case 1:
                        comparison = p1.getLastName().compareTo(p2.getLastName());
                        break;
                    case 2:
                        comparison = p1.getPhoneNumber().compareTo(p2.getPhoneNumber());
                        break;
                }
                if (comparison > 0) {
                    contacts.set(j,p2);
                    contacts.set(j+1,p1);
                }
            }
        }
    }

    private void searchFirstName() {
        System.out.print("First name: ");
        String name = scanner.nextLine();
        Person p = searchByFirstName(name);

        if (p == null) {
            System.out.println(name + " is not in the list");
        } else {
            System.out.println(p);
        }
    }

    public Person searchByFirstName(String firstName) {
        for (Person p: contacts) {
            if (p.getFirstName().equals(firstName)) {
                return p;
            }
        }
        return null;
    }

    private void searchLastName() {
        System.out.print("Last name: ");
        String name = scanner.nextLine();
        Person p = searchByLastName(name);

        if (p == null) {
            System.out.println(name + " is not in the list");
        } else {
            System.out.println(p);
        }
    }

    public Person searchByLastName(String lastName) {
        for (Person p: contacts) {
            if (p.getLastName().equals(lastName)) {
                return p;
            }
        }
        return null;
    }

    private void searchPhoneNumber() {
        System.out.print("Phone Number: ");
        String phone = scanner.nextLine();
        Person p = searchByPhoneNumber(phone);

        if (p == null) {
            System.out.println(phone + " is not in the list");
        } else {
            System.out.println(p);
        }
    }

    public Person searchByPhoneNumber(String phoneNumber) {
        for (Person p: contacts) {
            if (p.getPhoneNumber().equals(phoneNumber)) {
                return p;
            }
        }
        return null;
    }

    public void listStudents() {
        for (Person p: contacts) {
            if (p instanceof Student) {
                System.out.println(p);
            }
        }
    }

}

