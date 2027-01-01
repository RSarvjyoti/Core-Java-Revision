// package OOPs.Day03;

/**
 * Str
 */
public class Str {
    public static void main(String arg[]){
        // String str = new String("Sarvjyoti");
        // or
        String str = "Sarvjyoti";
        // System.out.println(str);

        StringBuffer sb = new StringBuffer("Sarvjyoti");
        // System.out.println(sb.capacity()); // 16
        sb.length();
        sb.append(" Shakya");
        System.out.println(sb);

        str = sb.toString(); // convert StringBuffer to String
        

    }
}