package kodewalaNoteStream;

import java.util.Map;
import java.util.stream.Collectors;

public class CountTheFrequencyOfEaCharacter {
    public static void main(String[] args) {
        String str= "banana";
      // Map<Character,Long> count= str.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(c -> c,Collectors.counting()));
     Map<Character,Long> count=   str.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(c -> c,Collectors.counting()));
        System.out.println(count);
        System.out.println("count frequency of each character for fetch");
        System.out.println("count of the number");
    }
}

//groupBy groups the character and Collectors.counting() returns Long
