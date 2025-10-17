/**************************************************************************
Program No	:03
Program Name	:Swap.java
Author		:Lasya
Date		:08/07/2025
Purpose		:Input output reading
**************************************************************************/
import java.util.Scanner;
public class SwapWithXOR 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number (a): ");
        int a = sc.nextInt();

        System.out.print("Enter another number (b): ");
        int b = sc.nextInt();

        System.out.println("Before swapping: a = " + a + ", b = " + b);

        // XOR-based swap logic
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After swapping: a = " + a + ", b = " + b);
    }
}
