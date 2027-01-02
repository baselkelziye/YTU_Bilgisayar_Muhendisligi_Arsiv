public class Main {
    public static void main(String[] args) {
        Hospital hospital = new Hospital(4);

        WardBed w1 = hospital.createWardBed(101, 2500.0, "Cardiology");
        IcuBed i1 = hospital.createIcuBed(12, 9000.0, 3);
        WardBed w2 = hospital.createWardBed(102, 2200.0, "Pediatrics");
        IcuBed i2 = hospital.createIcuBed(14, 7000.0, 2);
        WardBed w3 = hospital.createWardBed(205, 2000.0, "Orthopedics");

        hospital.addBed(w1);
        hospital.addBed(i1);
        hospital.addBed(w2);
        hospital.addBed(i2);

        System.out.println("BEDS");
        hospital.printAllBeds();

        System.out.println("INFO");
        System.out.println("Room " + w2.getRoomNo());
        System.out.println("Department " + w2.getDepartment());
        System.out.println("Level " + i1.getLevel());
        w1.setDailyCost(2750.0);
        System.out.println("New cost " + w1.getDailyCost());

        System.out.println("ADMIT");
        hospital.admit(i1.getUniqueId());
        hospital.admit(w1.getUniqueId());
        hospital.admit(i1.getUniqueId());
        hospital.admit(i2.getUniqueId());
        hospital.admit("X99");

        System.out.println("DISCHARGE");
        hospital.discharge(i1.getUniqueId(), 4);
        hospital.discharge(w1.getUniqueId(), 2);
        hospital.discharge(w2.getUniqueId(), 1);

        System.out.println("BEDS");
        hospital.printAllBeds();
        hospital.addBed(w3);
    }
}
