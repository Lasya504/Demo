import java.util.*;

class Ticket {
    // Instance Variables
    String name;
    String source;
    String destination;
    String date;
    int seat;
    int fare;

    // Default Constructor
    public Ticket() {
        this.name = "Not Assigned";
        this.source = "Not Assigned";
        this.destination = "Not Assigned";
        this.date = "00-00-0000";
        this.seat = 0;
        this.fare = 0;
    }

    // Partial Constructor
    public Ticket(String name, String source) {
        this.name = name;
        this.source = source;
        this.destination = "Not Assigned";
        this.date = "00-00-0000";
        this.seat = 0;
        this.fare = 0;
    }

    // Fully Parameterized Constructor with validation
    public Ticket(String name, String source, String destination, String date, int seat, int fare) {
        this.name = name;
        this.source = source;
        this.destination = destination;
        this.date = date;
        if (seat >= 1 && seat <= 100 && fare >= 0) {
            this.seat = seat;
            this.fare = fare;
        } else {
            // Invalid seat/fare → default values
            this.seat = 0;
            this.fare = 0;
        }
    }

    // Method to apply seat-based discount
    public int getDiscountedFare() {
        if (seat >= 1 && seat <= 10) {
            return fare - 50;
        } else if (seat >= 11 && seat <= 20) {
            return fare - 25;
        } else if (seat > 20 && seat <= 100) {
            return fare;
        } else {
            return 0;
        }
    }

    // Display ticket details
    public void display(int ticketId) {
        System.out.println(ticketId + ". " + name + " | " + source + " → " + destination +
                " | " + date + " | Seat: " + seat + " | Fare: " + getDiscountedFare());
    }
}

// Driver class
public class TicketTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine()); // number of commands
        Ticket[] tickets = new Ticket[100];
        int count = 0;

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] parts = line.split(" ");

            switch (parts[0]) {
                case "DEFAULT":
                    tickets[count++] = new Ticket();
                    System.out.println("Tickets booked successfully.");
                    break;

                case "PARTIAL":
                    tickets[count++] = new Ticket(parts[1], parts[2]);
                    System.out.println("Tickets booked successfully.");
                    break;

                case "PARAM":
                    String name = parts[1];
                    String source = parts[2];
                    String dest = parts[3];
                    String date = parts[4];
                    int seat = Integer.parseInt(parts[5]);
                    int fare = Integer.parseInt(parts[6]);
                    tickets[count++] = new Ticket(name, source, dest, date, seat, fare);
                    System.out.println("Tickets booked successfully.");
                    break;

                case "DATE_QUERY":
                    String qdate = parts[1];
                    int dateCount = 0;
                    for (int j = 0; j < count; j++) {
                        if (tickets[j].date.equals(qdate)) {
                            dateCount++;
                        }
                    }
                    System.out.println("Number of tickets for " + qdate + ": " + dateCount);
                    break;

                case "DESTINATION_QUERY":
                    String city = parts[1];
                    int destCount = 0;
                    for (int j = 0; j < count; j++) {
                        if (tickets[j].destination.equals(city)) {
                            destCount++;
                        }
                    }
                    System.out.println("Number of tickets to " + city + ": " + destCount);
                    break;

                case "SHOW":
                    System.out.println("Ticket Records:");
                    int totalFare = 0;
                    for (int j = 0; j < count; j++) {
                        tickets[j].display(j + 1);
                        totalFare += tickets[j].getDiscountedFare();
                    }
                    System.out.println("Total Tickets: " + count);
                    System.out.println("Total collected fare: Rs " + totalFare);
                    break;
            }
        }
        sc.close();
    }
}
