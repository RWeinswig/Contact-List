public class Emperor extends Person{
    private String empire;
    private boolean BCE;

    //  Supers first name, phone number and last name
    // Takes in BCE and empire
    public Emperor(String firstName, String lastName, String phoneNumber, String empire, boolean BCE) {
        super(firstName, lastName, phoneNumber);
        this.empire = empire;
        this.BCE = BCE;
    }

    public String getEmpire() {
        return empire;
    }

    public boolean isBCE() {
        return BCE;
    }

    @Override
    // Overrides to string
    public String toString() {
        return super.toString() + " Empire: " + empire + " Was before BCE: " + BCE;
    }
}
