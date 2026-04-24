class Calculator {
    public int add(int n1, int n2, int n3){
        return n1+n2+n3;
    }

    public int add(int n1, int n2){
        return n1 + n2;
    }

    public double add(double n1, int n2){
        return n1 + n2;
    }
}

// Method Overloading : with same name but parameter is different 
public class Oop2 {
    public static void main(String[] args) {
        Calculator obj = new Calculator();
        int res1 = obj.add(3, 3, 4); // 10
        int res2 = obj.add(res1, 5); // 15
        double res3 = obj.add(res1, res2); // 25.0

        System.out.println(res3);
    }
}
