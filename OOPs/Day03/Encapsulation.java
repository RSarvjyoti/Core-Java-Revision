/**
 * Encapsulation
 */
class Human {
    private String name;
    private int age;

    // getter and setter method
    public int getAge(){
        return age;
    }

    public void setAge(int age){
        this.age = age;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }
}

public class Encapsulation {
    public static void main(String args[]){
        Human obj = new Human();
        // obj.name = "Sarvjyoti";
        // obj.age = 20;

        obj.setAge(22);
        obj.setName("Annu");

        // System.out.println(obj.name + " " + obj.age);
        System.out.println(obj.getName() + " " + obj.getAge());
    }
}
