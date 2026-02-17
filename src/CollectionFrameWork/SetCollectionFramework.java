package CollectionFrameWork;

import java.util.HashSet;

public class SetCollectionFramework {
    public static void main(String[] args) {
        HashSet<String> names
            = new HashSet<>();
        names.add("apple");
        names.add("orange");
        names.add("pear");
        names.add("grape");
        names.add("lemon");
        names.remove("apple");

        boolean isExisted = names.contains("lemon");
        for (String name : names) {
            System.out.println(name);
        }
        System.out.println(names);
    }
}
