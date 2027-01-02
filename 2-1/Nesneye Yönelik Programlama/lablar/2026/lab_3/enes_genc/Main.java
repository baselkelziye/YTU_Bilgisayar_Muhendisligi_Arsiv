public class Main {
    public static void main(String[] args) {
        SmartHome home = new SmartHome(2500);

        Device heater = new Heater("Bedroom Heater", Room.BEDROOM, 1950);
        Lamp lamp = new Lamp("Kitchen Lamp", Room.KITCHEN, 60);
        Device garageHeater = new Heater("Garage Heater", Room.GARAGE, 1000);

        home.addDevice(heater);
        home.addDevice(lamp);
        home.addDevice(garageHeater);

        System.out.println(heater.getName() + " power: " + heater.getPower());

        try {
            lamp.setBrightness(150);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        lamp.setBrightness(50);
        System.out.println(lamp.getName() + " power: " + lamp.getPower());

        try {
            lamp.turnOff();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            home.turnOn(0);
            System.out.println("Device 0 is on");
            home.turnOn(2);   // 2000 + 1050 = 3050 > 2500: error
            System.out.println("Device 2 is on");
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Total power: " + home.totalPower());
        }

        home.turnOn(1);
        try {
            home.turnOn(1);
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Total power: " + home.totalPower());

        try {
            home.getDevice(5);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: Invalid device index.");
        }

        Room[] rooms = Room.values();
        for (int i = 0; i < rooms.length; i++) {
            System.out.println(rooms[i] + " turned off: " + home.turnOffRoom(rooms[i]));
        }
        System.out.println("Total power: " + home.totalPower());
    }
}
