public class Main {
    public static void main(String[] args) {
        SmartHome home = new SmartHome(2030.0);

        Heater h1 = new Heater("Bedroom Heater", Room.BEDROOM, 1950.0); // 1950 + 50 = 2000.0 W
        Lamp l1 = new Lamp("Kitchen Lamp", Room.KITCHEN, 60.0);
        Heater h2 = new Heater("Garage Heater", Room.GARAGE, 1500.0);

        home.addDevice(h1);
        home.addDevice(l1);
        home.addDevice(h2);

        System.out.println(h1.getName() + " power: " + h1.getPower());

        try {
            l1.setBrightness(150);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        l1.setBrightness(50); // 60 * 50 / 100 = 30.0 W
        System.out.println(l1.getName() + " power: " + l1.getPower());

        try {
            l1.turnOff();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        home.turnOn(0);
        System.out.println("Device 0 is on");

        try {
            home.turnOn(2); // 2000 + 1550 > 2030 -> Limit aşımı
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Total power: " + home.totalPower());

        try {
            home.turnOn(0); // Zaten açık
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        home.turnOn(1); // 2000 + 30 = 2030.0 (Tam limite eşit, kabul edilir)
        System.out.println("Total power: " + home.totalPower());

        try {
            home.turnOn(99);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: Invalid device index.");
        }

        System.out.println(Room.KITCHEN + " turned off: " + home.turnOffRoom(Room.KITCHEN));
        System.out.println(Room.BEDROOM + " turned off: " + home.turnOffRoom(Room.BEDROOM));
        System.out.println(Room.GARAGE + " turned off: " + home.turnOffRoom(Room.GARAGE));
        System.out.println("Total power: " + home.totalPower());
    }
}
