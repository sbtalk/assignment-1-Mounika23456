package org.example.Question3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class LambdaDemo {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(20,50,22,35,34,86,4,8,1,12,11,86,9,57,43);
        list.stream().filter(n->n%2==0).forEach(System.out::println);

        int sum = list.stream().reduce(0, (n,m) -> n+m);
        System.out.println( sum);

        list.stream().sorted(Comparator.reverseOrder()).forEach(n -> System.out.print(n + " "));
        System.out.println();



    }
}
