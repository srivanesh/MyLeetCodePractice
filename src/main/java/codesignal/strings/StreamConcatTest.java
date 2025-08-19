package codesignal.strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Collectors;

public class StreamConcatTest {
    public static void main(String[] args) {
        ArrayList<String> strings = new ArrayList<>(Arrays.asList("Hello", " World!", " Java", " Streams!"));
        String result = strings.stream().collect(Collectors.joining());
        System.out.println(result);  // Output: "Hello World! Java Streams!"
    }
}
