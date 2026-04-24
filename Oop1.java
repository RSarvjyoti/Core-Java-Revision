class  Calculator {

    public int add(int n1, int n2){
        int res = n1 + n2;
        return res;
    }

    public int sub(int n1, int n2){
        int res = n1 - n2;
        return res;
    }

    public int mul(int n1, int n2){
        int res = n1 * n2;
        return res;
    }
}

public class Oop1 {
    public static void main(String[] args) {
        int n1 = 2, n2 = 4;
        // int res = n1 + n2;
        // System.out.println(res)
        Calculator calc = new Calculator();
        int res = calc.add(n1, n2);
        System.out.println("n1 + n2 = " + (res));

        int res1 = calc.sub( n1, n2);
        System.out.println("n1 - n2 = " + (res1));

        int res3 = calc.mul(n1, n2);
        System.out.println("n1 *  n2 = "+ (res3));
    }
}
