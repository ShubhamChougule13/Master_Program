import java.util.ArrayList;
import java.util.Scanner;

public class UniqueNum {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();

        System.out.println("Enter numbers:");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();
            list.add(num);
        }

        System.out.println("Unique numbers:");

        for (int i = 0; i < list.size(); i++) {

            int num = list.get(i);

            if (list.indexOf(num) == list.lastIndexOf(num)) {
                System.out.println(num);
            }
        }

        sc.close();
    }
}