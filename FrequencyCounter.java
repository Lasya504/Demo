import java.util.Scanner;

public class FrequencyCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter array elements separated by space:");
        String input = sc.nextLine();
        String[] tokens = input.split(" "); // Split input by spaces
        
        int n = tokens.length;
        int[] arr = new int[n];
        int[] fr = new int[n];
        
        // Convert String tokens to integers
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(tokens[i]);
            fr[i] = -1; // Initialize frequency array
        }
        
        // Count frequencies
        for (int i = 0; i < n; i++) {
            if (fr[i] == -1) {
                int count = 1;
                for (int j = i + 1; j < n; j++) {
                    if (arr[i] == arr[j]) {
                        count++;
                        fr[j] = 0;
                    }
                }
                fr[i] = count;
            }
        }
        
        // Print frequencies
        for (int i = 0; i < n; i++) {
            if (fr[i] != 0) {
                if (fr[i] == 1) {
                    System.out.println(arr[i] + " frequency " + fr[i]);
                } else {
                    System.out.println(arr[i] + " frequencies " + fr[i]);
                }
            }
        }
        
        sc.close();
    }
}
