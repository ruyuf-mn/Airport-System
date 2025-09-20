package Airport_System;

public class Passenger extends Person {

    private String Passport_Num;
    private String nationality;

    public Passenger(String name, String phone, String Passport_Num, String nationality) {
        super(name, phone);
        this.Passport_Num = Passport_Num;
        this.nationality = nationality;
    }

    public String getPassport_Num() {
        return Passport_Num;
    }

    public void setPassport_Num(String Passport_Num) {
        this.Passport_Num = Passport_Num;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    @Override
    public String toString() {
        return super.toString() + "\n Passport Number: " + Passport_Num + "\n Nationality: " + nationality;
    }

}
