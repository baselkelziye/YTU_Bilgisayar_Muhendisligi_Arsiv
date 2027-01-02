public class Heater implements Device {
    public static final double FAN_POWER = 50.0;
    private String name;
    private Room room;
    private boolean on;
    private double power;

    public Heater(String name, Room room, double power) {
        this.name = name;
        this.room = room;
        this.power = power;
        this.on = false;
    }

    public String getName() {
        return this.name;
    }

    public Room getRoom() {
        return this.room;
    }

    public boolean isOn() {
        return this.on;
    }

    public void turnOn() {
        if (this.on) throw new IllegalStateException("Device is already on.");
        this.on = true;
    }

    public void turnOff() {
        if (!this.on) throw new IllegalStateException("Device is already off.");
        this.on = false;
    }

    public double getPower() {
        return this.power + FAN_POWER;
    }
}
