package kodewalaNoteStream;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Demo {
    public static void main(String[] args) {
        System.out.println("reverse a string ");
        String word="hello world";
      String res= Arrays.stream(word.split(" ")).map(w -> new StringBuilder(w).reverse().toString()).collect(Collectors.joining(" "));
        System.out.println(res);
        System.out.println("adding some functionality to remote");
        System.out.println("hey this is a new functionality");
        System.out.println("2nd code");

    
    

    }
}
