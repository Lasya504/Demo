/************************************************
 
Program No.   :07
Program Name  :Customer.java
Author        :24EU04005
Date          :11-07-2025
Purpose       :Implemant types of variables

************************************************/
import java.util.Scanner;

public class Customer
{
	//Instace variable
	double customer_bill;
	//Static variable
	static double total_sales=0;
	//process method
	public void processBill()
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter no.of items:");
		//Local Variable
		int n=sc.nextInt();
		for(int i=1;i<=n;i++)
		{		
			System.out.print("Enter the the item name "+i +":");    
			String item_name=sc.nextLine();
			sc.next();
			System.out.print("Enter the the item Price "+i +":");
			double item_price=sc.nextDouble();
			double discount=0.0;
			if(item_price>500)
			{
				discount=item_price*0.05;
			}
			double final_price=item_price-discount;
			System.out.println("Final Price of item"+i+":"+final_price);
			customer_bill=customer_bill+final_price;	
			
			
			
		}
		System.out.println("Customer Bill:"+customer_bill);
		total_sales+=customer_bill;	
		
	}
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		String choice=null;
		//Creating Obj
		do
		{
			Customer obj=new Customer();
			obj.processBill();
			System.out.println("Are you a nxt customer:Yes/No");
			choice=sc.next();
		}while(choice.equals("Yes")||choice.equals("yes")||choice.equals("YES"));
		System.out.println("Total Sales:"+total_sales);
	}
		

}
