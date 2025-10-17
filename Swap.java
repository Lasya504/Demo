/**************************************************************************
Program No	:06(1)
Program Name	:SwapUsingTemporary.java
Author		:Lasya
Date		:08-07-2025
Purpose		:Input output reading
**************************************************************************/
import java.util.Scanner;

public class SwapUsingTemporary 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number (a): ");
        int a = sc.nextInt();

        System.out.print("Enter another number (b): ");
        int b = sc.nextInt();

        System.out.println("Before swapping: a = " + a + ", b = " + b);

        // Swapping using a temporary variable
        int temp = a;
        a = b;
        b = temp;

        System.out.println("After swapping: a = " + a + ", b = " + b);
    }
}