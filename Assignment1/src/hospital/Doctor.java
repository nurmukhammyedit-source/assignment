package hospital;
public class Doctor {
    private String name;
    private String job;
    private int experience;
    private double salary;
    private boolean isAvailable;

    public Doctor() {
    }

    public Doctor(String name, String job, int experience,
                  double salary, boolean isAvailable) {
        this.name = name;
        this.job = job;
        this.experience = experience;
        this.setSalary(salary);
        this.isAvailable = isAvailable;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return this.name;
    }
    public void setJob(String job) {
        this.job = job;
    }
    public String getJob() {
        return this.job;
    }
    public void setExperience(int experience) {
        this.experience = experience;
    }
    public int getExperience() {
        return this.experience;
    }
    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Invalid salary!");
        }
    }
    public double getSalary() {
        return this.salary;
    }
    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }
    public boolean getAvailable() {
        return this.isAvailable;
    }
    public double calculateSAY() {
        return this.salary * 12;
    }
    public void increaseSalary() {
        if (experience >= 15) {
            this.salary += 150000.00;
        } else if (experience >= 10) {
            this.salary += 100000.00;
        } else if (experience > 5) {
            this.salary += 50000.00;
        } else {
            System.out.println("We can't increase your salary!");
        }
    }
}
