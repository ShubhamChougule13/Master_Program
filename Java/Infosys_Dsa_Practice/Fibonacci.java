import java.util.Scanner;
public class Fibonacci {
    public static void main(String [] args){
         Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();        // 1st term = 0, 2nd term = 1
        long a = 0, b = 1;
        for (int i = 1; i < n; i++) {
            long c = a + b;          // next term
            a = b;                   // slide forward
            b = c;
        }
        System.out.println(a);
        sc.close();
    }
}
