package hospital;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Patient patient1 = new Patient();


        System.out.print("Enter patient name: ");
        patient1.setName(input.nextLine());
        System.out.print("Enter patient age: ");
        patient1.setAge(input.nextInt());
        System.out.print("Enter blood type: ");
        patient1.setBlood(input.next());
        System.out.print("Enter height (m): ");
        patient1.setHeight(input.nextFloat());
        System.out.print("Enter weight (kg): ");
        patient1.setWeight(input.nextFloat());
        patient1.setRecovered(false);
        System.out.println("\n");

        System.out.println("BMI: " + patient1.calculateBMI());
        System.out.println("Before: " + patient1.getRecovered());
        patient1.recover();
        System.out.println("After: " + patient1.getRecovered());
        System.out.println("\n");

        Doctor doctor1 = new Doctor("Arman", "Cardiologist", 5, 350000, true);
        Doctor doctor2 = new Doctor("Dias", "Dentist", 12, 500000, false);
        Doctor doctor3 = new Doctor("Aigerim", "Neurologist", 17, 650000, true);
        Doctor[] doctors = {doctor1, doctor2, doctor3};
        for (int i = 0; i < doctors.length; i++) {
            System.out.println("Doctor name: " + doctors[i].getName());
            System.out.println("job: " + doctors[i].getJob());
            System.out.println("Experience: " + doctors[i].getExperience());
            System.out.println("Salary before: " + doctors[i].getSalary());
            doctors[i].increaseSalary();
            System.out.println("Salary after: " + doctors[i].getSalary());
            System.out.println("Annual salary: " + doctors[i].calculateSAY());
            System.out.println("\n");
        }
        Appointment appointment1 = new Appointment(102, patient1.getName(), doctor1.getName(),
                "25.12.2026", 15000.0, false);
        System.out.println("Appointment Information");
        System.out.println("Appointment Number: " + appointment1.getAppointment());
        System.out.println("Patient: " + appointment1.getPatientName());
        System.out.println("Doctor: " + appointment1.getDoctorName());
        System.out.println("Date: " + appointment1.getDate());
        System.out.println("Price: " + appointment1.getPrice());
        System.out.println("\n");

        System.out.println("Discount price: " + appointment1.getDiscount(20));
        System.out.println("Before: " + appointment1.getCompleted());
        appointment1.completeAppointment();
        System.out.println("After: " + appointment1.getCompleted());
        System.out.println("Total appointment " + Appointment.getTotalAppointment());

        input.close();
    }
}