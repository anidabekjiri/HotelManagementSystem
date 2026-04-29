package hotel;

public abstract class Staff {

    private String staffId;
    private String name;
    private String department;

    // Constructor
    public Staff(String staffId, String name, String department) {
        this.staffId = staffId;
        this.name = name;
        this.department = department;
    }

    // Getters
    public String getStaffId() { return staffId; }
    public String getName() { return name; }
    public String getDepartment() { return department; }

    // Abstract method - each staff type performs duties differently
    public abstract void performDuties();

    // Method overloading - greet with and without guest name
    public void greet() {
        System.out.println("Hello! Welcome to our hotel. I am " + name + ".");
    }

    public void greet(String guestName) {
        System.out.println("Hello " + guestName + "! Welcome to our hotel. I am " + name + ".");
    }

    @Override
    public String toString() {
        return "Staff{" +
                "staffId='" + staffId + '\'' +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                '}';
    }
}