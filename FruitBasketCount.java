import java.util.Scanner;

public class FruitBasketCount {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter number of baskets: ");
		int n = sc.nextInt();

		int[] arr = new int[n];

		for (int i = 0; i < n; i++) {
			System.out.print("Enter number of apples in basket[" + (i + 1) + "]: ");
			arr[i] = sc.nextInt();
		}

		int totalApples = 0;
		int maxApples = arr[0];
		int maxIndex = 0;

		for (int i = 0; i < n; i++) {
			totalApples += arr[i];
			if (arr[i] > maxApples) {
				maxApples = arr[i];
				maxIndex = i;
			}
		}

		System.out.println("\nTotal apples: " + totalApples);
		System.out.println("Maximum apples in a basket: " + maxApples);
		System.out.println("Basket number with max apples: " + (maxIndex + 1));

		sc.close();
	}
}
