package Airport_System;

public class Flight {

    private Employee Pilot;
    private String Flight_number;
    private int Flight_duration;
    private String Destination;
    private int Max_seats;

    private SinglyLinkedList<Booking> bookingList;
    private SinglyLinkedList<Passenger> passenger;

    public Flight(Employee Pilot, String Flight_number, int Flight_duration, String Destination, int Max_seats) {
        this.Pilot = Pilot;
        this.Flight_number = Flight_number;
        this.Flight_duration = Flight_duration;
        this.Destination = Destination;
        this.Max_seats = Max_seats;
        bookingList = new SinglyLinkedList<>();
        passenger = new SinglyLinkedList<>();
    }

    public void addBooking(Booking booking) {
        bookingList.addLast(booking);
    }

    public Employee getPilot() {
        return Pilot;
    }

    public void setPilot(Employee Pilot) {
        this.Pilot = Pilot;
    }

    public String getFlight_number() {
        return Flight_number;
    }

    public void setFlight_number(String Flight_number) {
        this.Flight_number = Flight_number;
    }

    public int getFlight_duration() {
        return Flight_duration;
    }

    public void setFlight_duration(int Flight_duration) {
        this.Flight_duration = Flight_duration;
    }

    public String getDestination() {
        return Destination;
    }

    public void setDestination(String Destination) {
        this.Destination = Destination;
    }

    public int getMax_seats() {
        return Max_seats;
    }

    public void setMax_seats(int Max_seats) {
        this.Max_seats = Max_seats;
    }

    public SinglyLinkedList<Booking> getBookingList() {
        return bookingList;
    }

    public void setBookingList(SinglyLinkedList<Booking> bookingList) {
        this.bookingList = bookingList;
    }

    public void display() {
        System.out.println("-----Flight Info------");
        System.out.println("Flight Number: " + getFlight_number());
        System.out.println("Flight duration" + getFlight_duration());
        System.out.println("Destination: " + getDestination());
        System.out.println("Max Seats: " + getMax_seats());
        System.out.println("Flight Pilot" + getPilot());

    }

   @Override
    public String toString() {
        return  Pilot + "\n Flight Number: " + Flight_number + "\n Flight Duration: " + Flight_duration + "\n Destination: " + Destination +"\n Max Seats: " + Max_seats +"\n -------------------------------------";
    }

}
