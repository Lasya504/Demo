package smarthome.devices;

public class SmartLight implements SmartDevice {
    private boolean isOn = false;

    public void turnOn() {
        isOn = true;
        System.out.println("Smart Light is turned ON.");
    }

    public void turnOff() {
        isOn = false;
        System.out.println("Smart Light is turned OFF.");
    }

    public String getStatus() {
        return isOn ? "Smart Light is ON." : "Smart Light is OFF.";
    }
}
