package kodewalaNoteStream;

public class FirstNonRepetedCharacter {
    public static void main(String[] args) {
        String str= "HelloH";
       Character newstr= str.chars().mapToObj(c -> (char)c).filter(ch -> str.indexOf(ch)== str.lastIndexOf(ch)).findFirst().orElse(null);
       System.out.println(newstr);
    }
}
