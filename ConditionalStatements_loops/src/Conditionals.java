import java.util.Scanner;

class Conditionals {
    public static void main(String[] args) {

        /*
            Syntax for if-else:

            if (boolean expression T or F){
                // body
            } else if () {
               // body
            } else {
                // body
            }
         */

//        int salary = 35000;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your yearly salary: ");
        int salary = input.nextInt();

        if (salary >= 10000 & salary <= 20000){
            System.out.println("Average Salary");
        } else if (salary >= 20000 & salary <= 30000){
            System.out.println("Good Salary");
        } else if (salary >= 30000 & salary <= 50000) {
            System.out.println("Very Good Salary!");
        }
    }
}