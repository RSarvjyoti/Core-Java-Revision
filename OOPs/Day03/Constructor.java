// package OOPs.Day03;

class Human{
    private int age;
    private String name;

    // public Human(){ // default constructor
    //     age = 16;
    //     name = "Priya";
    // }

    public Human(int age, String name){ // parameterized constructor
        this.age = age;
        this.name = name;
    }

    public int getAge(){
        return age;
    }

    public String getName(){
        return name;
    }


}

public class Constructor {
    public static void main(String arg[]){
        Human obj = new Human(15, "Utsav");
        System.out.println(obj.getName() + "  " + obj.getAge());
    }
}
