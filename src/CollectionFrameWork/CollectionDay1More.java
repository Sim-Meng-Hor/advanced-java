package CollectionFrameWork;

import java.util.ArrayList;
import java.util.Vector;

public class CollectionDay1More {
    public static void main(String[] args) {
        Vector<Integer> integers
                = new Vector<>();
        integers.add(1);
        integers.add(2);
        integers.removeFirst(); // remove first
        integers.size(); // element
        integers.clear(); // clear all the element inside the list
        integers.forEach(System.out::println); //

    }
}
