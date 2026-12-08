import java.util.Scanner;
public class GcdLcm {
    public static void main (String [] args){

        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long b = sc.nextLong();
        long x = a, y = b;
        while(y != 0){
            long temp = y;
            y = x % y;
            x = temp;
        }
        System.out.println("GCD: " + x);
        System.out.println("LCM: " + (a / x * b));
        sc.close();
    }
      
}
