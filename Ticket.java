/**************************************************************************
Program N0	:16
Program Name:Ticket.java
Author		:Lasya
Date		:
Purpose		:Classes and Objects and constructers
**************************************************************************/
import java.util.Scanner;
public class Ticket
{
	String name;
	String source;
	String destination;
	String date;
	int seat;
	int fare;
	
	// NO-arg constructor
	public Ticket()
	{
		name="Guest";
		source="Not assigned";
		destination = "Not assigned";
		date = "00-00-0000";
		seat = 0;
		fare = 10;
	}

	//Overloaded constructor
	public Ticket(String name, String source)
	{
		this.name = name;
		this.source = source;
		destination = "Not assigned";
		date = "00-00-0000";
		seat = 0;
		fare = 10;
	}
	
	//Parameterized constructor
	public Ticket(String name, String source , String destination, String date, int seat , int fare)
	{
		this.name = name;
		this.source = source;
		this.destination = destination;
		this.date = date;
		this.seat = seat;
		this.fare = fare;

	}
	
	//instance methods to be added
	public int getDiscountedFare()
	{
		if (seat >=1 && seat<=10)
			return (fare-50);
		else if(seat>=11 && seat <=20)
			return (fare-25);
		else if (seat>20)
			return fare;
		else
			return 0;
			
	}
	
	//Add instance method display
	public void display(int ticketid)
	{
		int finalFare = getDiscountedFare();
		System.out.println("Ticket "+ ticketid +": "+name+ " , "+ source + " -> "+ destination +" , Date : "+date+ ", seat : "+seat+", Fare: Rs."+finalFare);

	}
}

class TicketTest
{
	public static void main(String args[])
	{
		System.out.println("Enter number of entries ");
		Scanner sc = new Scanner(System.in);
		int total = Integer.parseInt(sc.nextLine());

		Ticket tickets[]= new Ticket[total];
		int count = 0;
		while(count<total && sc.hasNextLine())
		{
			String line = sc.nextLine();
			String parts[]=line.split(" ");
			if(parts[0].equals("DEFAULT"))
			{
				tickets[count++]=new ticket();
			}
			else if(parts[0].equals("PARTIAL"))
			{
				tickets[count++]= new Ticket(parts[1],parts[2]);
			}
			else if (parts[0].equals("PARAM"))
			{
				int seat =  Integer.parseInt(parts[5]);
                int fare = Integer.parseInt(parts[6]);
				if(seat>=1 && seat<=100)
				{
					tickets[count++]=new Ticket(parts[1],parts[2],parts[3],parts[4],seat,fare);
				}
                else
                {
                    System.out.println("Inavlid Seat No.: "+ seat +" Ticket stored with default values.");
                    tickets[count++]= new Ticket();
                }
			}
            else if (parts[0].equals("DATE_QUERY"))
            {
                String qdate = parts[1];
                int found = 0;
                for(int i=0;i<count;i++)
                {
                    if(tickets[i].date.equals(qdate))
                    {
                        found++;
                    }
                }
                System.out.println("Date "+ qdate +" has "+ found +"ticket(s)");

            }
             else if (parts[0].equals("DESTINATION_QUERY"))
            {
                String city = parts[1];
                int found = 0;
                for(int i=0;i<count;i++)
                {
                    if(tickets[i].destination.equals(city))
                    {
                        found++;
                    }
                }
                System.out.println("Destination "+ city + " has " + found +"ticket(s)");

            }
            else if (parts[0].equals("SHOW"))
            {
                int totalFare = 0;
                for(int i=0;i<count;i++)
                {
                    tickets[i].display(i+1);
                    totalFare+= getDiscountedFare();
                }
                System.out.println("");
            }
		}
	}
}














