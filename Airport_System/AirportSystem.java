package Airport_System;

import java.util.InputMismatchException;
import java.util.Scanner;

public class AirportSystem{

    public static void main(String[] args) {

        SinglyLinkedList<Booking> bookingList = new SinglyLinkedList<>();
        LLQueue<Flight> flightQueue = new LLQueue<>();
        Scanner input = new Scanner(System.in);
        SinglyLinkedList<Passenger> passenger = new SinglyLinkedList<>();

        Passenger p1 = new Passenger("Maram", "0987654", "SU9988", "Saudi");
        Passenger p2 = new Passenger("Nora", "998877", "SU7766", "Saudi");
        Passenger p3 = new Passenger("Noah", "224455", "SU5533", "American");
        Passenger p4 = new Passenger("Jack", "997744", "SU0872", "British");

        Employee e1 = new Employee("Fahad", "887766", "Pilot");
        Employee e2 = new Employee("Khalid", "224411", "Pilot");
        Employee e3 = new Employee("Ibrahim", "339988", "Pilot");
      

        Flight f1 = new Flight(e1, "SV2009", 9, "Madrid", 700);
        Flight f2 = new Flight(e2, "SV3998", 6, "Rome", 300);
        Flight f3 = new Flight(e3, "SV5009", 18, "Los Angeles", 200);
       
        flightQueue.Enqueue(f1);
        flightQueue.Enqueue(f2);
        flightQueue.Enqueue(f3);
     

        Booking b1 = new Booking("Emirates", "First Class", p1, f1);
        Booking b2 = new Booking("Saudi", "Business", p2, f2);
        Booking b3 = new Booking("Flynas", "Economy Class", p3, f3);
        Booking b4 = new Booking("Emirates", "First Class", p4, f3);

        bookingList.addFirst(b1);
        bookingList.addLast(b2);
        bookingList.addLast(b3);
        bookingList.addLast(b4);

        passenger.addFirst(p1);
        passenger.addLast(p2);
        passenger.addLast(p3);
        passenger.addLast(p4);

        System.out.println("** Welcome To Saudi Airport System **");
        int option = 0;
        do {
            try {
                System.out.print("\n1. Show All Flights\n"
                        + "2. Add Flight\n"
                        + "3. Flights To City\n"
                        + "4. Search Flight\n"
                        + "5. Longest Flight\n"
                        + "6. Next Flight\n"
                        + "7. Merge Passengers\n"
                        + "8. Count Passengers By Nationality\n"
                        + "9. First Class Passengers\n"
                        + "10.Exit\n"
                        + "->> ");
                option = input.nextInt();
                switch (option) {
                    case 1:

                        flightQueue.display();
                        break;
                    case 2:
                        addFlight(flightQueue);

                        break;
                    case 3:
                        System.out.println("Enter the city: ");
                        String city = input.next();
                        LLQueue<Flight> destinationFlights = flightQueue.destinationFlights(city);

                        destinationFlights.display();

                        break;

                    case 4:
                        System.out.println("Enter the flight number: ");
                        String flightNum = input.next();
                        Flight f = flightQueue.searchFlight(flightNum);
                        System.out.println(f);

                        break;

                    case 5:
                        f = flightQueue.longestFlight();
                        System.out.println(f);
                        break;
                    case 6:
                        Flight nextFlight = flightQueue.first();
                        System.out.println(nextFlight);

                        break;

                    case 7:

                        bookingList.mergePassengers(bookingList);
                        bookingList.display();
                        break;
                    case 8:
                        System.out.println("Enter Passenger Nationality: ");
                        String Nationality = input.next();
                        System.out.println("The Number of " + Nationality + " Passengers:" + bookingList.countPassengerNationality(Nationality));
                        System.out.println("----------------------------");
                        break;
                    case 9:

                        bookingList.firstClassPassengers().display();
                        System.out.println("-------------------------");
                        break;
                    case 10:
                        System.out.println("Thank you");

                        break;

                    default:
                        System.out.println("Invalid option");
                }
            } catch (InputMismatchException ex) {
                System.err.println("invalid input");
                input.next();
            }

        } while (option != 10);

    }

    public static void addFlight(LLQueue<Flight> flightQueue) {

        Scanner input = new Scanner(System.in);

        System.out.println("Employee Name:");
        String name = input.next();
        System.out.println("Employee Phone:");
        String phone = input.next();
        System.out.println("Employee Job title:");
        String job = input.next();
        Employee emp = new Employee(name, phone, job);
        System.out.println("Flight Number:");
        String Flight_number = input.next();
        System.out.println("Flight Duration:");
        int Flight_duration = input.nextInt();
        System.out.println("Flight Destination:");
        String des = input.next();
        System.out.println("Max Seats:");
        int seats = input.nextInt();

        Flight flight = new Flight(emp, Flight_number, Flight_duration, des, seats);

        flightQueue.Enqueue(flight);
    }

}
