package kodewalaNoteStream;

import java.util.*;
import java.util.stream.Collectors;

public class FindAllDuplicateElementInList {
    public static void main(String[] args) {
        List<Integer> nums= Arrays.asList(1,2,2,4,2,5,6,3,4,5);
        Set<Integer> duplicatenum =new HashSet<>();
        Set<Integer> duplicate =new HashSet<>();
        nums.stream().filter(n-> !duplicatenum.add(n)).filter(duplicate::add).forEach(System.out::println);
        System.out.println("new line");
        nums.stream().filter(n -> Collections.frequency(nums,n)>1).collect(Collectors.toSet()).forEach(System.out::println);

    }
}
