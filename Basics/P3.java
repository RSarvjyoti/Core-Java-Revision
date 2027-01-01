class P3 {
    public static void main(String[] args) {
        // int x = 10;
        // int y = 40;
        // int z = 30;
        
        // if(x>y && x>z)
        //     System.out.print(x);
        // else if(y>z)
        //     System.out.print(y);
        // else
        //     System.out.print(z);

        int num = 9;
        boolean res;

        // ternary operator
        res = num%2==0? true : false;
        System.out.println(res);

        // switch case statement
        int n = 7;
        switch (n) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Trusday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invailid day");
                break;
        }


    }
}