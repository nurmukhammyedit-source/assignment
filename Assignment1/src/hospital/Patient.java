package hospital;
public class Patient {
    private String name;
    private int age;
    private String blood;
    private float height;
    private float weight;
    private boolean isRecovered;

    public Patient(){}

    public Patient(String name, int age, String blood,
                   float height, float weight, boolean isRecovered){
        this.name = name;
        this.setAge(age);
        this.blood = blood;
        this.setHeight(height);
        this.setWeight(weight);
        this.isRecovered = isRecovered;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return this.name;
    }
    public void setAge(int age){
        if(age > 0){
            this.age = age;
        } else {
            System.out.println("Invalid age!");
        }
    }
    public int getAge(){
        return this.age;
    }
    public void setBlood(String blood){
        this.blood = blood;
    }
    public  String getBlood(){
        return this.blood;
    }
    public void setHeight(float height){
        if(height > 0){
            this.height = height;
        } else {
            System.out.println("Invalid Height!");
        }
    }
    public float getHeight(){
        return this.height;
    }
    public void setWeight(float weight){
        if(weight > 0){
            this.weight = weight;
        } else {
            System.out.println("Invalid weight!");
        }
    }
    public float getWeight(){
        return this.weight;
    }
    public void setRecovered(boolean isRecovered){
        this.isRecovered = isRecovered;
    }
    public boolean getRecovered(){
        return this.isRecovered;
    }
    public float calculateBMI(){
        if(this.height > 0 && this.weight > 0){
            return this.weight/(this.height*this.height);
        } else {
            return 0.0f;
        }
    }
    public void recover(){
        this.isRecovered = true;
    }
}
