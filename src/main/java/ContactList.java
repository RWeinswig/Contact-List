import java.util.ArrayList;
import java.util.Scanner;

// Manages list of contacts and provides the menu interface

public class ContactList {
    // Scanner used for input
    Scanner scanner = new Scanner(System.in);
    // Stores all contacts (Students and emperors which are both people)
    private ArrayList<Person> contacts;

    // Construcotr initializes
    public ContactList() {
        contacts = new ArrayList<>();
    }

    // Main program loops
    public void run() {
        int choice = -1;
        System.out.println("Welcome to your Contacts List");

        // Loops until user chooses to exit
        while (choice != 0) {
            printMenu();

            choice = scanner.nextInt();
            scanner.nextLine();
            switch(choice) {

                // Goes through each case as put in menu
                case 1:
                    addPerson();
                    break;
                case 2:
                    sort(0);
                    printContacts();
                    break;

                case 3:

                    sort(1);
                    printContacts();
                    break;

                case 4:
                    sort(2);
                    printContacts();
                    break;

                case 5:
                    listStudents();
                    break;
                case 6:
                    searchFirstName();
                    break;
                case 7:
                    searchLastName();
                    break;
                case 8:
                    searchPhoneNumber();
                    break;
                case 0:
                    System.out.println("Goodbye");
                }
            }
        }

    private void printMenu() {
        // Prints out all of the menu options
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

    // Takes in a perosn and adds to contacts
    public void addContact(Person person) {
        contacts.add(person);
    }

    public void addPerson() {
     // Collects user input and creates either a student or emperor
        System.out.print("Select a type of contact to add: \n 1. Student \n 2. Emperor ");
        int type = scanner.nextInt();
        scanner.nextLine();

        System.out.print("First name: ");
        String firstName = scanner.nextLine();
        System.out.print("Last name: ");
        String lastName = scanner.nextLine();
        System.out.print("Phone number: ");
        String phoneNumber = scanner.nextLine();

        // If they are a student
        // Asks for information and adds
        if (type == 1) {
            System.out.print("Grade: ");
            int grade = scanner.nextInt();
            scanner.nextLine();
            addContact(new Student(firstName, lastName, phoneNumber, grade));
        }
        else{
            // Otherwise creates the emperor
            System.out.print("Empire: ");
            String empire = scanner.nextLine();
            System.out.print("Was this emperor BCE? (true/false): ");
            boolean bce = scanner.nextBoolean();
            scanner.nextLine();
            addContact(new Emperor(firstName, lastName, phoneNumber, empire, bce));
        }
    }

    public void printContacts() {
        // Loops through all of the persons in the list and prints them out
        // Since emperors and students are persons, they are printed
        for (Person person: contacts) {
            System.out.println(person);
        }
    }

    // Bubble sort
    public void sort(int sortBy) {
        // Outer loops controls how many passes we make over the list
        // After each pass, largest element is "bubbled up to the end
        for (int i=0; i<contacts.size()-1; i++) {
            // Inner loop compares adjacent elemnts
            // -i -1 because last i elements are already sorted
            for (int j=0; j<contacts.size() - i - 1; j++){

                // Two neighboring contacrs
                Person p1 = contacts.get(j);
                Person p2 = contacts.get(j+1);

                // Stores result of comparison
                int comparison = 0;

                // Chooses which field to comppare based on sortBy
                switch(sortBy) {
                    case 0:
                        // Compares first name
                        comparison = p1.getFirstName().compareTo(p2.getFirstName());
                        break;
                    case 1:
                        // Compares last name
                        comparison = p1.getLastName().compareTo(p2.getLastName());
                        break;
                    case 2:
                        // Compares phone numbers
                        comparison = p1.getPhoneNumber().compareTo(p2.getPhoneNumber());
                        break;
                }
                // If in wrong spot, switch places
                if (comparison > 0) {
                    contacts.set(j,p2);
                    contacts.set(j+1,p1);
                }
            }
        }
    }

    // Takes in first name
    // Called by other function to check if it is inside of it
    public Person searchByFirstName(String firstName) {
        for (Person p: contacts) {
            // if the perosn exists, return them
            if (p.getFirstName().equals(firstName)) {
                return p;
            }
        }
        return null;
    }

    // Does same as last function except for last name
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

    // Takes in a first name through user input
    // Calls other function to check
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

    // Same as counterpart
    public Person searchByLastName(String lastName) {
        for (Person p: contacts) {
            if (p.getLastName().equals(lastName)) {
                return p;
            }
        }
        return null;
    }

    // Same as counterpart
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

    // Same as counterparts
    public Person searchByPhoneNumber(String phoneNumber) {
        for (Person p: contacts) {
            if (p.getPhoneNumber().equals(phoneNumber)) {
                return p;
            }
        }
        return null;
    }

    // Goes through all of the students and prints them out only
    public void listStudents() {
        for (Person p: contacts) {
            if (p instanceof Student) {
                System.out.println(p);
            }
        }
    }

}

