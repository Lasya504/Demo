package smarthome.devices;

public class SmartFan implements SmartDevice {
    private boolean isOn = false;

    public void turnOn() {
        isOn = true;
        System.out.println("Smart Fan is turned ON.");
    }

    public void turnOff() {
        isOn = false;
        System.out.println("Smart Fan is turned OFF.");
    }

    public String getStatus() {
        return isOn ? "Smart Fan is ON." : "Smart Fan is OFF.";
    }
}
