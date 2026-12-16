import java.util.ArrayList;

public class SmartHome {
    private ArrayList<Device> devices;
    private double powerLimit;

    public SmartHome(double powerLimit) {
        this.powerLimit = powerLimit;
        this.devices = new ArrayList<>();
    }

    public void addDevice(Device device) {
        devices.add(device);
    }

    public Device getDevice(int index) {
        return devices.get(index); // Geçersiz indekste ArrayList otomatik IndexOutOfBoundsException atar
    }

    public double totalPower() {
        double sum = 0.0;
        for (Device d : devices) {
            if (d.isOn()) {
                sum += d.getPower();
            }
        }
        return sum;
    }

    public void turnOn(int index) {
        Device d = getDevice(index);
        if (d.isOn()) {
            throw new IllegalStateException("Device is already on.");
        }
        if (totalPower() + d.getPower() > powerLimit) {
            throw new IllegalStateException("Power limit exceeded.");
        }
        d.turnOn();
    }

    public int turnOffRoom(Room room) {
        int count = 0;
        for (Device d : devices) {
            if (d.getRoom() == room && d.isOn()) {
                d.turnOff();
                count++;
            }
        }
        return count;
    }
}
