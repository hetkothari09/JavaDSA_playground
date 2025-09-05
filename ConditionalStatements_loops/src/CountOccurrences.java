import java.util.Scanner;

class CountOccurrences {
    public static void main(String[] args) {

        /*
            To count the number of occurrences in a given number.
            eg: 14255353 --- count the number of 5's
            opt1 -> convert to a string and then iterate through it.
            opt2 -> find the remainder of the number (modulus % 10) it always gives the last digit, check if
                    that number is the given number, if not then divide that number by 10, it removes the last digit
                    because it's an integer datatype and not a float datatype.
         */

        Scanner input = new Scanner(System.in);

        System.out.print("Enter input number: ");
        int inputNum = input.nextInt();
        System.out.print("Count occurrences of which number: ");
        int targetNum = input.nextInt();

        int count = 0;

        while(inputNum > 0){
            int remainder = inputNum % 10;
            if (remainder == targetNum){
                count += 1;
            }
            inputNum /= 10;
        }
        System.out.println("The number of occurrences of " + targetNum + " were " + count);
    }
}