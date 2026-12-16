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

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Room getRoom() {
        return room;
    }

    @Override
    public boolean isOn() {
        return on;
    }
    /*Unchecked Exception: IllegalStateException ve IllegalArgumentException sınıfları
    RuntimeException'dan türediği için metot imzalarına throws yazmana gerek yoktur. */
    @Override
    public void turnOn() {
        if (on) {
            throw new IllegalStateException("Device is already on.");
        }
        on = true;
    }

    @Override
    public void turnOff() {
        if (!on) {
            throw new IllegalStateException("Device is already off.");
        }
        on = false;
    }

    @Override
    public double getPower() {
        return power + FAN_POWER;
    }
}
