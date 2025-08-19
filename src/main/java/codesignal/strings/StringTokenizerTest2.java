package codesignal.strings;

class StringTokenizerTest2 {
    public static void main(String[] args) {
        String employeeData = "Alice,Developer,3|Bob,Manager,1|Charlie,Designer,4";
        String[] employeeList = employeeData.split("\\|");

        for (String employee : employeeList) {
            // TODO: Tokenize the employee data and determine if training refresh is needed
            System.out.println(employee);
            String[] tokens = employee.split(",");
            String name = tokens[0];
            String role = tokens[1];
            int yearsSinceTraining = Integer.parseInt(tokens[2]);
            System.out.println("Name: " + name + ", Role: " + role + ", Years since training: " + yearsSinceTraining);
            if(yearsSinceTraining < 2) {
                System.out.println("Training refresh needed for " + name);
            } else {
                System.out.println("No training refresh needed for " + name);
            }
            // TODO: Display the result in format: Name: <name> - Role: <role> - Years since training: <years> - <training status>
        }
    }
}
