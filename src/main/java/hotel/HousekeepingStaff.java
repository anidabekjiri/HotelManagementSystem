package hotel;

public class HousekeepingStaff extends Staff {

    // Constructor
    public HousekeepingStaff(String staffId, String name) {
        super(staffId, name, "Housekeeping");
    }

    @Override
    public void performDuties() {
        System.out.println(getName() + " is cleaning rooms and restocking supplies.");
    }

    @Override
    public String toString() {
        return "HousekeepingStaff{" +
                "staffId='" + getStaffId() + '\'' +
                ", name='" + getName() + '\'' +
                ", department='" + getDepartment() + '\'' +
                '}';
    }
}
