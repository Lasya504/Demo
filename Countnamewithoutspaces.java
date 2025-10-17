/**************************************************************************
Program No	:05(2)
Program Name	:CountNameWithoutSpaces.java
Author		:Lasya
Date		:08-07-2025
Purpose		:Input output reading
**************************************************************************/
import java.util.Scanner;

public class CountNameWithoutSpaces 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        // Replace all spaces with an empty string
        String withoutSpace = name.replace(" ", "");

        // Count the number of characters excluding spaces
        int count = withoutSpace.length();

        System.out.println("Number of characters (excluding spaces): " + count);
    }
}