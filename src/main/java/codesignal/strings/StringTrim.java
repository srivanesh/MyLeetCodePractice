package codesignal.strings;

public class StringTrim {
    public static void processAstronautData(String data) {
        String[] details = data.split(";");

        for (String detail : details) {

            // TODO: Split the detail into astronaut name and planet,
            //       and strip away the whitespace.

            String[] parts = detail.trim().split("-");
            String name = parts[0];
            String planet = parts[1];
            System.out.println("Astronaut: " + name + " is exploring " + planet);


            // TODO: Print the statement in the format "Astronaut [name] is exploring [planet]."
        }
    }

    public static void main(String[] args) {
        String astronautData = "    Neil-Mars; Buzz-Jupiter; Sally-Venus    ";
        processAstronautData(astronautData);
    }
}
