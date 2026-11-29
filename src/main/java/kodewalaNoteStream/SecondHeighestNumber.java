package kodewalaNoteStream;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SecondHeighestNumber {
    public static void main(String[] args) {
        List<Integer> nums= Arrays.asList(1,2,3,4,5);
        nums.stream().sorted((a,b) ->b-a).skip(1).findFirst().ifPresent(System.out::println);
    }
}
