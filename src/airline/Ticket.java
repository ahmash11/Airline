package airline;

public class Ticket extends Flight{

    double ticketPrice;
    String passangerName;


    public Ticket(String flightNumber, String departureCity, String arrivalCity, int availableSeats, double ticketPrice, String passangerName )
    {
       super(flightNumber, departureCity, arrivalCity, availableSeats);
       this.ticketPrice=ticketPrice;
       this.passangerName=passangerName;

    }

    public void calcTotalTickPrice(int tickCount){
        double totalPrice;
        totalPrice = ticketPrice*tickCount;
        System.out.println("The total tickets price is " + totalPrice);
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("The passenger name is: " + passangerName + " Their ticket price is: ");
    }
}
