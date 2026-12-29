package collections.Set;

import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {
        TreeSet<Integer> treeSet = new TreeSet<>();

        treeSet.add(20);
        treeSet.add(17);
        treeSet.add(25);
        treeSet.add(22);
        treeSet.add(89);

        System.out.println(treeSet);
    }
}
