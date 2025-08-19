package codesignal.strings;

public class TokenazitionTest {

    public static void main(String[] args) {
        String sentence = "Java is an amazing language!";
        String[] tokens = sentence.split(" ");

        for (String token : tokens) {
            System.out.println(token);
        }
    }
}
