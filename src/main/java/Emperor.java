public class Emperor extends Person{
    private String empire;
    private boolean BCE;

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
    public String toString() {
        return super.toString() + " Empire: " + empire + "\n Was before BCE: " + BCE;
    }
}
