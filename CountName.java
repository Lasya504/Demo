/**************************************************************************
Program N0	:05
Program Name	:CountName.java
Author		:Lasya
Date		:08/07/2025
Purpose		:Input output reading
**************************************************************************/
import java.util.Scanner;

public class CountName 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        // Count the number of characters in the string
        int count = name.length();

        System.out.printf("Your name: %-10s | Total length: %d", name, count);
    }
}