class P1 {
    public static void main(String[] args) {
        System.out.println("Hello");
        // Primitive Data types
        byte b = 5;
        short s = 325;
        int i = -28;
        long l = 23445087263748l;
        float f = 2.5f;
        double d = 2.5;
        char c = 'S';
        boolean bo = true;
        
        // Litrals
        int num = 0b101;
        int amount = 10_00_000;
        char a = 'a';
        a++;
        System.out.println(num); // 5
        System.out.println(amount); // 1000000
        System.out.println(a); // b

        // Type conversion and casting
        int data = 257;
        byte k = (byte) data;
        System.out.println(k); // 1
        float fl = 5.6f;
        int z = (int) fl;
        System.out.println(z);
    }
}