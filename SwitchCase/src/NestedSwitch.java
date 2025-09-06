import java.util.Scanner;

class NestedSwitch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Employee id: ");
        int empId = input.nextInt();

        System.out.print("Enter department name: ");
        String department = input.next();

        switch (empId) {
            case 1 -> System.out.println("Het Kothari");
            case 2 -> System.out.println("Kishan Rathod");
            case 3 -> {
                switch (department.toLowerCase()) {
                    case "it" -> System.out.println("Dhruv from IT department!");
                    case "hr" -> System.out.println("Meet from HR department!");
                    default -> System.out.println("Invalid Department!");
                }
            }
            default -> System.out.println("Invalid Employee ID!");
        }
    }
}