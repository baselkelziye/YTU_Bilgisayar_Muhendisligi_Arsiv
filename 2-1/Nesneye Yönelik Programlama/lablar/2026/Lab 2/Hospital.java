import java.util.ArrayList; // Bunu yazmalıydık

public class Hospital {
    private ArrayList<Bed> beds;
    private int capacity;
    private int serialCounter;

    public Hospital(int capacity) {
        this.capacity = capacity;
        this.beds = new ArrayList<>();
        this.serialCounter = 300; // Tanımda verildi
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void addBed(Bed b) {
        if (beds.size() >= capacity) {
            System.out.println("Hospital is full");
            return;
        }
        beds.add(b);
    }

    public WardBed createWardBed(int roomNo, double dailyCost, String department) { // Listeye ekleMEyin denmişti. Sadece oluşturuyoruz
        return new WardBed(roomNo, dailyCost, department, serialCounter++);
    }

    public IcuBed createIcuBed(int roomNo, double dailyCost, int level) {
        return new IcuBed(roomNo, dailyCost, level, serialCounter++);
    }

    public void printAllBeds() {
        for (Bed b : beds) {
            System.out.println(b);
        }
    }

    public Bed findById(String id) {
        for (Bed b : beds) {
            if (b.getUniqueId().equals(id)) {
                return b;
            }
        }
        return null;
    }

    public void admit(String id) {
        Bed b = findById(id);
        if (b == null) {
            System.out.println(id + " not found");
        } else if (b.isOccupied()) {
            System.out.println(id + " already occupied");
        } else {
            b.setOccupied(true);
            System.out.println(id + " admitted");
        }
    }

    public void discharge(String id, int days) {
        Bed b = findById(id);
        if (b == null) {
            System.out.println(id + " not found");
        } else if (!b.isOccupied()) {
            System.out.println(id + " already empty");
        } else {
            double totalCost = b.calculateCost(days);
            b.setOccupied(false);
            System.out.println(id + " discharged " + totalCost + " TL");
        }
    }
}