package codesignal.strings;

import java.util.Arrays;
import java.util.List;


import java.util.ArrayList;

class StringStreamConcat {
    public static List<String> split(String s, String delimiter) {
        return Arrays.asList(s.split(delimiter));
    }

    // Modify this function to use Java's Stream API for joining strings.
    public static String join(List<String> list, String delimiter) {
        System.out.println("Joining list: " + list + " with delimiter: '" + delimiter + "'");
        // #TODO: Replace the following loop operations with Stream API string join ensuring it works also for variable number of fields
//        StringBuilder joined = new StringBuilder();
//        for (int i = 0; i < list.size(); i++) {
//            if (i != 0) {
//                joined.append(delimiter);
//            }
//            joined.append(list.get(i));
//        }
//        System.out.println("Joined result: " + joined);
//        return joined.toString();

        String joined = list.stream()
                .reduce((a, b) -> a + delimiter + b)
                .orElse("");
        System.out.println("Joined result: " + joined);
        return joined;
    }

    public static void main(String[] args) {
        String astronautsData = "Buzz Aldrin,1930;Yuri Gagarin,1934;Valentina Tereshkova,1937";
        List<String> astronautsList = split(astronautsData, ";");
        System.out.println("Astronauts List: " + astronautsList); // Should output: [Buzz Aldrin,1930, Yuri Gagarin,1934, Valentina Tereshkova,1937]

        List<String> cleanedAstronauts = new ArrayList<>();

        for (String astronaut : astronautsList) {
            cleanedAstronauts.add(
                    join(split(astronaut, ","), " ")
            );
        }

        for (String cleanedAstronaut : cleanedAstronauts) {
            System.out.println(cleanedAstronaut); // Should output: Buzz Aldrin 1930, Yuri Gagarin 1934, Valentina Tereshkova 1937
        }
    }
}
