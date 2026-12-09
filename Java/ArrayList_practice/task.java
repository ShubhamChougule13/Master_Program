
import java.util.*;

public class task {

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(60);
        list.add(20);
        list.add(40);
        list.add(50);
        list.add(15);
        list.add(40);

        System.out.println("Original List: " + list);


       

        System.out.println("Even Numbers:");

        for (int i = 0; i < list.size(); i++) {

            if (list.get(i) % 2 == 0) {
                System.out.println(list.get(i));
            }
        }


   

        int count = 0;

        for (int i = 0; i < list.size(); i++) {

            if (list.get(i) % 2 == 0) {
                count++;
            }
        }

        System.out.println("Count of Even Numbers: " + count);


       

        ArrayList<Integer> evenList = new ArrayList<>();

        for (int i = 0; i < list.size(); i++) {

            if (list.get(i) % 2 == 0) {
                evenList.add(list.get(i));
            }
        }

        System.out.println("Even List: " + evenList);
        System.out.println("Original List: " + list);


      

        System.out.println("3rd Number Before Sorting: " + list.get(2));


  

        Collections.sort(list);

        System.out.println("Sorted List: " + list);


   

        System.out.println("3rd Number After Sorting: " + list.get(2));


    

        String str = "programming";

        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (map.containsKey(ch)) {

                map.put(ch, map.get(ch) + 1);

            } else {

                map.put(ch, 1);
            }
        }

        System.out.println("Character Frequency: " + map);

    }
}
