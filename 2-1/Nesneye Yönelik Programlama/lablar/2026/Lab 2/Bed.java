public abstract class Bed {
    protected int roomNo;
    protected double dailyCost;
    protected String uniqueId;
    protected boolean occupied;

    public Bed(int roomNo, double dailyCost) {
        this.roomNo = roomNo;
        this.dailyCost = dailyCost;
        this.occupied = false;
    }

    protected abstract String generateUniqueIdBody(int serial);
    public abstract String getTypeName();

    public int getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(int roomNo) {
        this.roomNo = roomNo;
    }

    public double getDailyCost() {
        return dailyCost;
    }

    public void setDailyCost(double dailyCost) {
        this.dailyCost = dailyCost;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    public String getUniqueId() {
        return uniqueId;
    }

    public double calculateCost(int days) {
        return days * dailyCost;
    }

    @Override
    public String toString() {
        return getTypeName() + " " + uniqueId + " " + dailyCost + " TL " + (occupied ? "Occupied" : "Empty");
    }
}