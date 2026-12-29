package collections.Set;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.stream.Collectors;

public class LinkedHashSetDemo {
    public static void main(String[] args) {
        LinkedHashSet<Integer> lhs = new LinkedHashSet<>(Arrays.asList(10,20,30,40,12,23,67,99));

        System.out.println(lhs);

        System.out.println(lhs.size());


//        lhs.stream().filter()
    }
}
