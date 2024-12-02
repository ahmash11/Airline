package airline;

public class Flight {
    private String flightNumber;
    private String departureCity;
    private String arrivalCity;
    private int availableSeats;
    private static int totalFlights=0;

    public Flight(String flightNumber, String departureCity, String arrivalCity, int availableSeats){
        this.flightNumber=flightNumber;
        this.departureCity=departureCity;
        this.arrivalCity=arrivalCity;
        this.availableSeats=availableSeats;
        totalFlights++;
    }

    public static int getTotalFlights(){
        return totalFlights;
    }

    public void displayDetails()
    {
        System.out.println("The flight number is: "+ flightNumber + " Leaving from " + departureCity +" Arriving to ");
    }
    public void displayDetails(String hi)
    {
        System.out.println("The flight number is: "+ flightNumber + " The departure city is " + departureCity +" The arrival city" + arrivalCity);
    }

    public void checkSeatAvailability(){
        if (availableSeats > 0){
            System.out.println("There are available seats");
        }
        else
        {
            System.out.println("Sorry, no seats left");
        }

    }
}
