package hospital;
public class Appointment {
    private int appointment;
    private String patientName;
    private String doctorName;
    private String date;
    private double price;
    private boolean isCompleted;
    private static int totalAppointment = 0;

    public Appointment(){
        totalAppointment++;
    }

    public Appointment(int appointment, String patientName, String doctorName,
                       String date, double price, boolean isCompleted){
        this.setAppointment(appointment);
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.date = date;
        this.price = price;
        this.isCompleted = isCompleted;

        totalAppointment++;
    }

    public void setAppointment(int appointment){
        if(appointment > 0){
            this.appointment = appointment;
        } else {
            System.out.println("Invalid number");
        }
    }
    public int getAppointment(){
        return this.appointment;
    }
    public void setPatientName(String patientName){
        this.patientName = patientName;
    }
    public String getPatientName(){
        return this.patientName;
    }
    public void setDoctorName(String doctorName){
        this.doctorName = doctorName;
    }
    public String getDoctorName(){
        return this.doctorName;
    }
    public void setDate(String date){
        this.date = date;
    }
    public String getDate(){
        return this.date;
    }
    public void setPrice(double price){
        this.price = price;
    }
    public double getPrice(){
        return this.price;
    }
    public void setCompleted(boolean isCompleted){
        this.isCompleted = isCompleted;
    }
    public boolean getCompleted(){
        return this.isCompleted;
    }
    public double getDiscount(double discount){
        if(discount >= 0 && discount <= 100){
            return this.price - (this.price * discount/100);
        } else {
            System.out.println("Invalid discount!");
            return this.price;
        }
    }
    public void completeAppointment() {
        if (!this.isCompleted) {
            this.isCompleted = true;
            System.out.println("Appointment completed!");
        } else {
            System.out.println("Appointment is already completed!");
        }
    }
    public static int getTotalAppointment(){
        return totalAppointment;
    }

}
