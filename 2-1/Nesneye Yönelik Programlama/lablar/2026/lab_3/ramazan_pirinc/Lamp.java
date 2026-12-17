public class Lamp implements Device {
    private String name;
    private Room room;
    private boolean on;
    private double maxPower;
    private int brightness;

    public Lamp(String name, Room room, double maxPower) {
        this.name = name;
        this.room = room;
        this.maxPower = maxPower;
        this.on = false;
        this.brightness = 100;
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
        // DİKKAT: maxPower double olduğu için soldan sağa çarpma ondalıklı bölme yapar!
        return maxPower * brightness / 100;
    }

    public void setBrightness(int brightness) {
        if (brightness < 1 || brightness > 100) {
            throw new IllegalArgumentException("Brightness must be between 1 and 100.");
        }
        this.brightness = brightness;
    }
}
