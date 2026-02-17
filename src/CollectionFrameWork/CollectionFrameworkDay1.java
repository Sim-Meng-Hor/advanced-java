package CollectionFrameWork;

import java.util.ArrayList;

public class CollectionFrameworkDay1 {
    public static void main(String[] args) {
        ArrayList<Integer> list
                = new ArrayList<>();

        // Add
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        System.out.println(list);

        //remove
        list.removeFirst(); // remove first element
        list.remove(1); // remove using index
        list.removeLast(); // remove last element
        System.out.println("Size Of ArrayList: " + list.size());

        // clear
        list.clear();
        System.out.println(list);






    }
}
