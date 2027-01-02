import java.util.ArrayList;

public class Hospital {
    private ArrayList<Bed> beds;
    private int capacity;
    private int serialCounter;

    public Hospital(int capacity) {
        this.capacity = capacity;
        this.beds = new ArrayList<>();
        this.serialCounter = 300;
    }

    public int getCapacity() {
		return this.capacity;
    }

    public void setCapacity(int capacity) {
		this.capacity = capacity;
    }

    public void addBed(Bed b) {
        if (this.beds.size() == this.capacity) {
            System.out.println("Hospital is full");
            return;
        }

        this.beds.add(b);
    }

    public WardBed createWardBed(int roomNo, double dailyCost, String department) {
        return new WardBed(roomNo, dailyCost, department, this.serialCounter++);
    }

    public IcuBed createIcuBed(int roomNo, double dailyCost, int level) {
        return new IcuBed(roomNo, dailyCost, level, this.serialCounter++);
    }

    public void printAllBeds() {
        for (Bed b: this.beds) {
            System.out.println(b); //toString
        }
    }

    public Bed findById(String id) {
        for (Bed b: this.beds) {
            if (b.getUniqueId().equals(id)) return b;
        }

        return null;
    }

    public void admit(String id) {
        Bed bed = this.findById(id);
        if (bed == null) {
            System.out.println(id + " not found");
            return;
        }

        if (bed.isOccupied()) {
            System.out.println(id + " already occupied");
            return;
        }

        bed.setOccupied(true);
        System.out.println(id + " admitted");
    }

    public void discharge(String id, int days) {
        Bed bed = this.findById(id);
        if (bed == null) {
            System.out.println(id + " not found");
            return;
        }

        if (!bed.isOccupied()) {
            System.out.println(id + " already empty");
            return;
        }

        double cost = bed.calculateCost(days);
        bed.setOccupied(false);

        System.out.println(id + " discharged " + cost + " TL");
    }
}