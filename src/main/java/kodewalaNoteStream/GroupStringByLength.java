package kodewalaNoteStream;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class GroupStringByLength {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("one","two","three","four","five","six","seven","eight","nine");
        System.out.println( list.stream().filter(n -> n.length()>=4).map(word -> word.toUpperCase()).collect( Collectors.groupingBy(list1 -> list1.length())));
    }
}
