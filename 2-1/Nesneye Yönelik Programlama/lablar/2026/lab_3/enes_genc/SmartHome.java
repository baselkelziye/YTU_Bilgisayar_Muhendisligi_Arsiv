import java.util.ArrayList;

public class SmartHome {
    private ArrayList<Device> devices;
    private double powerLimit;

    public SmartHome(double powerLimit) {
        this.devices = new ArrayList<>();
        this.powerLimit = powerLimit;
    }

    public void addDevice(Device device) {
        this.devices.add(device);
    }

    public Device getDevice(int index) {
        return this.devices.get(index);
    }

    public double totalPower() {
        double total = 0;

        for (Device d: this.devices) {
            if (d.isOn()) total += d.getPower();
        }

        return total;
    }

    public void turnOn(int index) {
        Device d = this.getDevice(index);

        if (d.isOn()) throw new IllegalStateException("Device is already on.");
        if (this.totalPower() + d.getPower() > this.powerLimit) throw new IllegalStateException("Power limit exceeded.");
        d.turnOn();
    }

    public int turnOffRoom(Room room) {
        int count = 0;

        for (Device d: this.devices) {
            if (d.getRoom().equals(room) && d.isOn()) {
                d.turnOff();
                count++;
            }
        }

        return count;
    }
}
