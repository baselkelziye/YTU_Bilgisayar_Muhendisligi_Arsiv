public final class IcuBed extends Bed {
    private int level;

    public IcuBed(int roomNo, double dailyCost, int level, int serial) {
        super(roomNo, dailyCost);
        this.level = level;
        this.uniqueId = generateUniqueIdBody(serial);
    }

    @Override
    protected String generateUniqueIdBody(int serial) {
        return "I" + serial;
    }

    @Override
    public String getTypeName() {
        return "IcuBed";
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }
}