package hotel;

public class Manager extends Staff {

    // Constructor
    public Manager(String staffId, String name) {
        super(staffId, name, "Management");
    }

    @Override
    public void performDuties() {
        System.out.println(getName() + " is overseeing hotel operations and managing staff.");
    }

    @Override
    public String toString() {
        return "Manager{" +
                "staffId='" + getStaffId() + '\'' +
                ", name='" + getName() + '\'' +
                ", department='" + getDepartment() + '\'' +
                '}';
    }
}
