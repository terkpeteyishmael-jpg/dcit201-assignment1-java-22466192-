// Terkpetey Ishmael Teye
// ID; 22466192
// question 3
public class Intern extends Employee {

    public Intern(String name, String staffId) {
        super(name, staffId, 1200);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}