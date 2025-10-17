package smarthome.devices;

public class SmartThermostat implements SmartDevice {
    private boolean isOn = false;

    public void turnOn() {
        isOn = true;
        System.out.println("Smart Thermostat is turned ON.");
    }

    public void turnOff() {
        isOn = false;
        System.out.println("Smart Thermostat is turned OFF.");
    }

    public String getStatus() {
        return isOn ? "Smart Thermostat is ON." : "Smart Thermostat is OFF.";
    }
}
