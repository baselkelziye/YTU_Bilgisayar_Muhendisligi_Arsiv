public class WardBed extends Bed {
    private String department;

    public WardBed(int roomNo, double dailyCost, String department, int serial) {
        super(roomNo, dailyCost);
        this.department = department;
        this.uniqueId = this.generateUniqueIdBody(serial);
    }

    public String getDepartment() {
        return this.department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    protected String generateUniqueIdBody(int serial) {
        return "W" + serial;
    }

    @Override
    public String getTypeName() {
        return "WardBed";
    }
}
