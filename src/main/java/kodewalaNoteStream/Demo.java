package kodewalaNoteStream;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Demo {
    public static void main(String[] args) {
        String word="hello world";
      String res= Arrays.stream(word.split(" ")).map(w -> new StringBuilder(w).reverse().toString()).collect(Collectors.joining(" "));
        System.out.println(res);
    }
}
