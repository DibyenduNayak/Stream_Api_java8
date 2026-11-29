package org.example.stream;

import java.util.List;
import java.util.stream.Collectors;

public class StreamExmp {
    public static void main(String[] args) {
       List<Integer> result = List.of(1,2,3,4,5,6,7,8,9);
                   result.stream().filter(n ->n%2==0).forEach(System.out::println);
     //   System.out.println(n1);
    }
}
