package codesignal.loops;


class StringTest {
    public static void main(String[] args) {
        // Given mission name
        String missionName = "Sort";

        // TODO: Print the original first and last character of the mission name
        System.out.println(missionName.charAt(0));
        System.out.println(missionName.charAt(missionName.length()-1));

        // TODO: Create a new string with the first letter as 'P' and last letter as 'k'
        String updatedMissionName = "P" + missionName.substring(1, missionName.length() - 1) + "k";

        // TODO: Print the updated mission name
        System.out.println(updatedMissionName);
    }
}