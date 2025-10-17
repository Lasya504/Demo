/**************************************************************************
Program No	:03
Program Name	:UserInputExample.java
Author		:Lasya
Date		:08-07-2025
Purpose		:Input output reading
**************************************************************************/
import java.util.scanner;
public class UserInputExample 
{
    public static void main(String[] args) 
    {
        Scanner console = new Scanner(System.in);

        System.out.print("How old are you? ");
        int age = console.nextInt();

        int years = 65 - age;

        System.out.println(years + " years until retirement!");
    }
}