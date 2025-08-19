package codesignal.strings;

public class CrewInfo {
    public static void main(String[] args) {
        // Space exploration crew members' data, containing their names, missions, and roles
        String crewData = "Neil,Armstrong,Apollo 11,C;Buzz,Aldrin,Apollo 11,P;Michael,Collins,Apollo 11,CM";

        // TODO: Split the crewData string into a list of individual crew member information using the appropriate delimiter
        String[] crewInfo = crewData.split(";");
        for (String member : crewInfo) {
            String[] memberToken = member.split(",");
            System.out.println(memberToken[0] + " " + memberToken[1] + " " + memberToken[2] + " " + memberToken[3]);
        }

        // TODO: Iterate over the list of crew member data

        // TODO: For each member, split their data string using commas as delimiters

        // TODO: Print the crew member's details in a formatted string

        // Expected output:
        // Neil Armstrong Apollo 11 C
        // Buzz Aldrin Apollo 11 P
        // Michael Collins Apollo 11 CM
    }
}
