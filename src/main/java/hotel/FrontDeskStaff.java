package hotel;

public class FrontDeskStaff extends Staff {

    // Constructor
    public FrontDeskStaff(String staffId, String name) {
        super(staffId, name, "Front Desk");
    }

    @Override
    public void performDuties() {
        System.out.println(getName() + " is checking in guests and managing reservations.");
    }

    @Override
    public String toString() {
        return "FrontDeskStaff{" +
                "staffId='" + getStaffId() + '\'' +
                ", name='" + getName() + '\'' +
                ", department='" + getDepartment() + '\'' +
                '}';
    }
}
