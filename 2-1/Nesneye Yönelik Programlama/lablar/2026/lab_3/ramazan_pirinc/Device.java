public interface Device {
    void turnOn();
    void turnOff();
    boolean isOn();
    double getPower();
    String getName();
    Room getRoom();
}
