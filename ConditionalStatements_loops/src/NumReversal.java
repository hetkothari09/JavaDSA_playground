import java.util.Scanner;

class NumReversal {
    public static void main(String[] args) {

        /*
            Reverse the number
         */

        Scanner input = new Scanner(System.in);

        System.out.print("Enter input number: ");
        int inputNum = input.nextInt();
        int newNum = 0;
        while (inputNum > 0){
            int remainder = inputNum % 10;
            inputNum /= 10;
            newNum = newNum * 10 + remainder;
        }
        System.out.println("The reversed number is : " + newNum);
    }
}