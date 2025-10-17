bbpackage smarthome.control;

import smarthome.devices.*;
import java.util.Scanner;

public class SmartHomeControlPanel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SmartDevice device = null;

        System.out.println("Welcome to Smart Home Control Panel");
        System.out.println("Choose device to control:");
        System.out.println("1. Smart Light");
        System.out.println("2. Smart Fan");
        System.out.println("3. Smart Thermostat");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1: device = new SmartLight(); break;
            case 2: device = new SmartFan(); break;
            case 3: device = new SmartThermostat(); break;
            default:
                System.out.println("Invalid choice!");
                System.exit(0);
        }

        int action;
        do {
            System.out.println("\n1. Turn ON");
            System.out.println("2. Turn OFF");
            System.out.println("3. Get Status");
            System.out.println("4. Exit");
            System.out.print("Choose an action: ");
            action = sc.nextInt();

            switch (action) {
                case 1: device.turnOn(); break;
                case 2: device.turnOff(); break;
                case 3: System.out.println(device.getStatus()); break;
                case 4: System.out.println("Exiting control panel..."); break;
                default: System.out.println("Invalid action!");
            }
        } while (action != 4);

        sc.close();
    }
}
