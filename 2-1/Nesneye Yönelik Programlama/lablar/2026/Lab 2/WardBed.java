public final class WardBed extends Bed { // extends Bed kısmını biz yazmalıydık
    private String department;

    public WardBed(int roomNo, double dailyCost, String department, int serial) {
        super(roomNo, dailyCost);
        this.department = department;
        this.uniqueId = generateUniqueIdBody(serial);
    }

    @Override
    protected String generateUniqueIdBody(int serial) {
        return "W" + serial;
    }

    @Override
    public String getTypeName() {
        return "WardBed";
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}