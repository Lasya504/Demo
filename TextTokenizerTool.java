import java.util.Scanner;
import java.util.StringTokenizer;
public class TextTokenizerTool {
    // Method to tokenize based on delimiter
    public static void tokenizeText(String input, String delimiter) {
        StringTokenizer st = new StringTokenizer(input, delimiter);
        int tokenNumber = 1;
        while (st.hasMoreTokens()) {
            System.out.println("Token " + tokenNumber + ": " + st.nextToken());
            tokenNumber++;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a line of text or list of items:");
        String input = sc.nextLine();
        System.out.println("\n--- Delimiter Menu ---");
        System.out.println("1. Tokenize using space");
        System.out.println("2. Tokenize using comma");
        System.out.println("3. Tokenize using tab");
        System.out.print("Enter your choice (1–3): ");
        int choice = sc.nextInt();
        String delimiter;
        switch (choice) {
            case 1:
                delimiter = " ";
                System.out.println("\nTokenizing by space:");
                break;
            case 2:
                delimiter = ",";
                System.out.println("\nTokenizing by comma:");
                break;
            case 3:
                delimiter = "\t";
                System.out.println("\nTokenizing by tab:");
                break;
            default:
                delimiter = " ";
                System.out.println("\nInvalid choice! Defaulting to space.");
        }
        tokenizeText(input, delimiter);
        sc.close();
    }
}
