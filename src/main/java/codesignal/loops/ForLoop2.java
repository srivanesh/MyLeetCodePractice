package codesignal.loops;


import java.util.ArrayList;
import java.util.Arrays;

class ForLoop2 {
    public static void main(String[] args) {
        ArrayList<Integer> temperatures = new ArrayList<>(Arrays.asList(25, 30, 18, 22, 30, 35));

        // TODO: break the loop when encountering a temperature under 20
        for (int temp : temperatures) {
            if (temp > 32) {
                System.out.println("It is very hot.");
                break;
            } else if (temp > 25) {
                System.out.println("It is warm outside.");
                continue;
            }
            else if(temp < 20 ){
                break;
            }
            System.out.println("Might be chilly, dress appropriately.");
        }
    }
}
