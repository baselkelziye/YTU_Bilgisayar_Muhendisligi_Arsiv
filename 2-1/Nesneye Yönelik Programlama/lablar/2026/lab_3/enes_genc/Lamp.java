public class Lamp implements Device {
    private String name;
    private Room room;
    private boolean on;
    private double maxPower;
    private int brightness;

    public Lamp(String name, Room room, double maxPower) {
        this.name = name;
        this.room = room;
        this.on = false;
        this.maxPower = maxPower;
        this.brightness = 100;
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
        return this.maxPower * this.brightness / 100;
    }

    public void setBrightness(int brightness) {
        if (brightness < 1 || brightness > 100)
            throw new IllegalArgumentException("Brightness must be between 1 and 100.");

        this.brightness = brightness;
    }
}
