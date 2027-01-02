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
		return this.roomNo;
    }

    public void setRoomNo(int roomNo) {
        this.roomNo = roomNo;
    }

    public double getDailyCost() {
		return this.dailyCost;
    }

    public void setDailyCost(double dailyCost) {
		this.dailyCost = dailyCost;
    }

    public boolean isOccupied() {
		return this.occupied;
    }

    public void setOccupied(boolean occupied) {
		this.occupied = occupied;
    }

    public String getUniqueId() {
		return this.uniqueId;
    }

    public double calculateCost(int days) {
		return this.dailyCost * days;
    }

    @Override
    public String toString() {
        String status;
        if (this.isOccupied()) status = "Occupied";
        else status = "Empty";

       return this.getTypeName() + " " + this.getUniqueId() + " " + this.getDailyCost() + " TL " + status;
    }
}