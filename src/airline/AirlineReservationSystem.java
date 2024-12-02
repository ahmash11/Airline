package airline;
import java.util.ArrayList;
import java.util.Scanner;


public class AirlineReservationSystem {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        ArrayList<Flight> fly = new ArrayList<>();
        ArrayList<Ticket> res = new ArrayList<>();

        while (true) {
            System.out.println("Air Reservation System");
            System.out.println("1) Add a flight");
            System.out.println("2) Reserve a ticket");
            System.out.println("3) Display all flights");
            System.out.println("4) View all reservations");
            System.out.println("5) Exit");


            System.out.println("Enter your operation number: ");
            int op = in.nextInt();
            switch (op) {
                case 1:
                    System.out.println("Enter flight number");
                    String fn = in.next();
                    System.out.println("Enter Departure city");
                    String dc = in.next();
                    System.out.println("Enter Arrival city");
                    String ac = in.next();
                    System.out.println("Enter Available seats number");
                    int as = in.nextInt();

                    fly.add(new Flight(fn, dc, ac, as));
                    break;
                case 2:
                    System.out.println("Enter flight number");
                    String nf = in.next();
                    System.out.println("Enter Departure city");
                    String cd = in.next();
                    System.out.println("Enter Arrival city");
                    String ca = in.next();
                    System.out.println("Enter Available seats number");
                    int sa = in.nextInt();
                    System.out.println("Enter Passenger name");
                    String pn = in.nextLine();
                    System.out.println("Enter Ticket price");
                    double tp = in.nextDouble();

                    res.add(new Ticket(nf, cd, ca, sa, tp, pn));
                    break;

                case 3:
                    for (Flight f : fly) {
                        f.displayDetails("yo");
                    }
                    break;
                case 4:
                    for (Ticket t : res) {
                        t.displayDetails();
                    }
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Enter a valid op number");
                    break;

            }


        }
    }

}
