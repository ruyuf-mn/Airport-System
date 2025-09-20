package Airport_System;

public class Employee extends Person {

    private String Job_title;

    public Employee(String name, String phone, String Job_title) {
        super(name, phone);
        this.Job_title = Job_title;
    }

    public String getJob_title() {
        return Job_title;
    }

    public void setJob_title(String Job_title) {
        this.Job_title = Job_title;
    }

    @Override
    public String toString() {
        return super.toString() + "\n Job Title: " + Job_title ;
    }

}
