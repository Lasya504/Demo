import java.io.*;
import java.util.Scanner;

public class RecipeManagementSystem {
    public static final String FILENAME = "recipes.txt"; // accessible within class

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("---- Recipe Management System ----");
            System.out.println("1. Add a new recipe");
            System.out.println("2. View all recipes");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addRecipe(sc);
                    break;
                case 2:
                    viewRecipes();
                    break;
                case 3:
                    System.out.println("Exiting Recipe Management System...");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 3);

        sc.close();
    }

    // Add recipe (Character Stream)
    public static void addRecipe(Scanner sc) {
        System.out.print("Enter recipe name: ");
        String name = sc.nextLine();
        System.out.print("Enter recipe instructions: ");
        String instructions = sc.nextLine();

        try (FileWriter fw = new FileWriter(FILENAME, true)) { // append mode
            fw.write("Recipe Name: " + name + System.lineSeparator());
            fw.write("Instructions: " + instructions + System.lineSeparator());
            fw.write(System.lineSeparator()); // separate recipes
            System.out.println("Recipe saved successfully!");
        } catch (IOException e) {
            System.out.println("Error writing recipe: " + e.getMessage());
        }
    }

    // View all recipes (Character Stream)
    public static void viewRecipes() {
        System.out.println("Recipes in the Recipe Book:");

        try (FileReader fr = new FileReader(FILENAME);
             BufferedReader br = new BufferedReader(fr)) {

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (FileNotFoundException e) {
            System.out.println("No recipes found.");
        } catch (IOException e) {
            System.out.println("Error reading recipes: " + e.getMessage());
        }
    }
}
