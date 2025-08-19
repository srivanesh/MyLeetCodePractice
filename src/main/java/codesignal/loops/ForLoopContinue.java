package codesignal.loops;


import java.util.ArrayList;
import java.util.Arrays;

class ForLoopContinue {
    public static void main(String[] args) {
        // List of temperatures with mixed weather conditions
        ArrayList<Integer> temperatures = new ArrayList<>(Arrays.asList(16, 21, 20, 14, 22, 19, 13));

        for (int temp : temperatures) {
            if(temp > 30){
                System.out.println("It's really hot." );
                break;
            }else if(temp < 20){
                System.out.println("It's quite chilly" );
                continue;
            }
            // TODO: Print "It's really hot." and exit the loop if temperature is above 30
            // TODO: Print "It's quite chilly." and skip to the next iteration if temperature is below 20
            System.out.println("Lovely weather.");
        }
    }
}