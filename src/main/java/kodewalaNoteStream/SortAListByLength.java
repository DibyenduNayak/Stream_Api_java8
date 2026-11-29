package kodewalaNoteStream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortAListByLength {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("banana","appl","orangee","grape");
        list.stream().sorted(Comparator.comparingInt(w -> w.length())).forEach(System.out::println);
    }
}
