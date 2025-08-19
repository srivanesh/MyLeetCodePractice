package codesignal.loops;

import java.util.Arrays;
import java.util.List;

class whileLoop3 {
    public static void main(String[] args) {
        List<Integer> temperatures = Arrays.asList(25, 21, 17, 28, 35, 19, 22);
        int i = 0;
        int listSize = temperatures.size();
        while (i < listSize) {
            if (temperatures.get(i) > 20) {
                System.out.println("Temperature " + temperatures.get(i) + " is greater than 20.");
                continue;
            }
            System.out.println("Temperature " + temperatures.get(i) + " might require a jacket.");
            i++;
        }
    }
}
