package Airport_System;

public class Booking {

    private int Booking_ID;
    private String Airlines_name;
    private String Travel_Class;
    private Passenger passenger;
    private Flight flight;

    public Booking() {
        this("", "", null, null);
    }

    public Booking(String Airlines_name, String Travel_Class, Passenger passenger, Flight flight) {
        this.Booking_ID = (int) (Math.random() * 20000);
        this.Airlines_name = Airlines_name;
        this.Travel_Class = Travel_Class;
        this.passenger = passenger;
        this.flight = flight;
    }

    public int getBooking_ID() {
        return Booking_ID;
    }

    public void setBooking_ID(int Booking_ID) {
        this.Booking_ID = Booking_ID;
    }

    public String getAirlines_name() {
        return Airlines_name;
    }

    public void setAirlines_name(String Airlines_name) {
        this.Airlines_name = Airlines_name;
    }

    public String getTravel_Class() {
        return Travel_Class;
    }

    public void setTravel_Class(String Travel_Class) {
        this.Travel_Class = Travel_Class;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public void display() {
        System.out.println("*** Booking Info ***");
        System.out.println("Booking id: " + getBooking_ID());
        System.out.println("Airline name: " + getAirlines_name());
        System.out.println("Passenger: " + getPassenger());
        System.out.println("Flight #: " + getFlight().getFlight_number());
        System.out.println("Flying To: " + getFlight().getDestination());

    }

    @Override
    public String toString() {
        return  " Booking ID: " + Booking_ID + "\n Airlines Name: " + Airlines_name + "\n Travel Class: " + Travel_Class + "\n Passenger: " + passenger + "\n Flight: " + flight ;
    }
    
    

}
