import java.util.Scanner;

class CalculatorApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Calculator App (Enter X to exit)!");
        int result = 0;

        while(true){
            System.out.println();
            System.out.print("Enter an operator: ");
            char operator = input.next().trim().charAt(0);
            if (operator == '+' || operator == '-' || operator == '/' || operator == '*'){
                System.out.print("Enter two numbers for the operation: ");
                int num1 = input.nextInt();
                int num2 = input.nextInt();

                if (operator == '+'){
                    result = num1 + num2;
                }
                if (operator == '-'){
                    result = num1 - num2;
                }
                if (operator == '/'){
                    if (num2 != 0){
                        result = num1 / num2;
                    }
                }
                if (operator == '*'){
                    result = num1 * num2;
                }
            }
            else if (operator == 'x' || operator == 'X'){
                break;
            }
            System.out.println("The result is: " + result);
        }
    }
}