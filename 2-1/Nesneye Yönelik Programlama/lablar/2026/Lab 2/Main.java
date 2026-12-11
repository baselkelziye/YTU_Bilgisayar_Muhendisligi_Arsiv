public class Main {
    public static void main(String[] args) {
        Hospital hospital = new Hospital(4);

        WardBed b1 = hospital.createWardBed(101, 2500.0, "Cardiology");
        IcuBed b2 = hospital.createIcuBed(201, 9000.0, 3);
        WardBed b3 = hospital.createWardBed(102, 2200.0, "Pediatrics");
        IcuBed b4 = hospital.createIcuBed(202, 7000.0, 2);

        hospital.addBed(b1);
        hospital.addBed(b2);
        hospital.addBed(b3);
        hospital.addBed(b4);

        System.out.println("BEDS");
        hospital.printAllBeds();

        System.out.println("\nINFO");
        System.out.println("Room " + b3.getRoomNo());
        System.out.println("Department " + b3.getDepartment());
        System.out.println("Level " + b2.getLevel());
        b1.setDailyCost(2750.0);
        System.out.println("New cost " + b1.getDailyCost());

        System.out.println("\nADMIT");
        hospital.admit("I301");
        hospital.admit("W300");
        hospital.admit("I301");
        hospital.admit("I303");
        hospital.admit("X99");

        System.out.println("\nDISCHARGE");
        hospital.discharge("I301", 4);
        hospital.discharge("W300", 2);
        hospital.discharge("W302", 1);

        System.out.println("\nBEDS");
        hospital.printAllBeds();

        System.out.println();
        WardBed b5 = hospital.createWardBed(103, 2000.0, "Neurology");
        hospital.addBed(b5);
    }
}