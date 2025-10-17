import java.util.Scanner;

public class ScientificDataProcessing {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Sensor readings (byte + short)
		System.out.print("Enter Sensor 1 Reading (byte): ");
		byte sensor1 = sc.nextByte();
		System.out.print("Enter Sensor 2 Reading (short): ");
		short sensor2 = sc.nextShort();
		int combinedResult = sensor1 + sensor2; // implicit type promotion

		// Base energy and scale factor
		System.out.print("\nEnter Base Energy Reading (int): ");
		int baseEnergy = sc.nextInt();
		System.out.print("Enter Scale Factor (float, e.g., 1.18): ");
		float scaleFactor = sc.nextFloat();
		float scaledEnergy = baseEnergy * scaleFactor; // implicit promotion

		// Precision constant for rounding
		System.out.print("\nEnter Precision Constant (double, e.g., 3.14159): ");
		double precisionConst = sc.nextDouble();
		int roundedValue = (int) precisionConst; // explicit type casting

		// Signal strength conversion
		System.out.print("Enter Signal Strength (float): ");
		float signalStrength = sc.nextFloat();
		short transmittedValue = (short) signalStrength; // explicit casting to short

		// Display results
		System.out.println("\n===== Processed Sensor Summary =====");
		System.out.println("Sensor 1 (byte): " + sensor1);
		System.out.println("Sensor 2 (short): " + sensor2);
		System.out.println("Combined Result (int): " + combinedResult + "\n");

		System.out.println("Base Energy (int): " + baseEnergy);
		System.out.println("Scale Factor (float): " + scaleFactor);
		System.out.println("Scaled Energy (float): " + scaledEnergy + "\n");

		System.out.println("Precision Constant (double): " + precisionConst);
		System.out.println("Rounded Value (int): " + roundedValue + "\n");

		System.out.println("Signal Strength (float): " + signalStrength);
		System.out.println("Converted for Transmission (short): " + transmittedValue);

		sc.close();
	}
}
