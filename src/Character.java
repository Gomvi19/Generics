public class Character {
    private String name;
    private String department;
    private int badgeNumber;

    //constructor
    public Character(String name, String department, int badgeNumber) {
        this.name = name;
        this.department = department;
        this.badgeNumber = badgeNumber;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public int getBadgeNumber() {
        return badgeNumber;
    }
    public void setBadgeNumber(int badgeNumber) {
        this.badgeNumber = badgeNumber;
    }

    //to string
    @Override
    public String toString() {
        return "Character: name: " + name + ", department: " + department + ", badgeNumber: " + badgeNumber;
    }
}
