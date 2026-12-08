import java.util.Scanner;
public class Palindrome {
    public static void main (System [] args){

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int rev = 0;
        int original = n;

        while(n > 0){
            rev = rev * 10 + n % 10;
            n = n / 10;

        }
        if(original == rev){
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }
        sc.close();
    }
}
