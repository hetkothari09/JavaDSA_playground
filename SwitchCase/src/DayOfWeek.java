import java.util.Scanner;

class DayOfWeek {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number of the week: ");
        int numWeek = input.nextInt();

        switch(numWeek){
            case 1 -> System.out.println("It stands for Monday!");
            case 2 -> System.out.println("It stands for Tuesday!");
            case 3 -> System.out.println("It stands for Wednesday!");
            case 4 -> System.out.println("It stands for Thursday!");
            case 5 -> System.out.println("It stands for Friday!");
            case 6 -> System.out.println("It stands for Saturday!");
            case 7 -> System.out.println("It stands for Sunday!");
            default -> System.out.println("Invalid day of week!");
        }

        // Multiple cases together

        switch (numWeek) {
            case 1, 2, 3, 4, 5 -> System.out.println("Weekday!");
            case 6, 7 -> System.out.println("Weekend!");
        }
    }
}