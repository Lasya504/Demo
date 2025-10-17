/************************************************
 
Program No.   :09
Program Name  :Result.java
Author        :Lasya
Date          :11-07-2025
Purpose       :Implemant types of variables

************************************************/

import java.util.Scanner;

public class Result
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter no of students: ");
		int n = sc.nextInt();
		sc.nextLine();
		for(int i=1;i<=n;i++)
		{
			System.out.print("Enter Student "+i+" marks: ");
			double marks = sc.nextDouble();
			if(marks>=40)
			{
				System.out.println("Student "+i+" scored marks:"+marks);
				System.out.println("Student "+i+" Passed");
			}
			else
			{
				System.out.println("Student "+i+" scored marks:"+marks);
				System.out.println("Student "+i+" Failed");
			}
		}

	}
}