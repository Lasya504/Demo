/**************************************************************************
Program No	:04
Program Name	:UserInputExample.java
Author		:Lasya
Date		:08-07-2025
Purpose		:Input output reading
**************************************************************************/
import java.util.Scanner;
public class PrintDetails 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter marks of Java: ");
        float marks = sc.nextFloat();

        System.out.println("Name: " + name + " | Marks: " + marks);
    }
}