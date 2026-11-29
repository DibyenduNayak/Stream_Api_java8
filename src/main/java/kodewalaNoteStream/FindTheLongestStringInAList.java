package kodewalaNoteStream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class FindTheLongestStringInAList {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("cat","elephant","hippopotamus","carrot");
      String reasult=  list.stream().max(Comparator.comparingInt(String::length)).orElse("");
      System.out.println(reasult);
    }
}
