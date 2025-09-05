import java.util.Scanner;

class LargestNum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter 3 numbers: ");
        int num1 = input.nextInt();
        int num2 = input.nextInt();
        int num3 = input.nextInt();
// Method 1
//        if (num1 > num2 & num1 > num3){
//            System.out.println("The largest number is: " + num1);
//        } else if (num2 > num1 & num2 > num3){
//            System.out.println("The largest number is: " + num2);
//        } else if (num3 > num1 & num3 > num2){
//            System.out.println("The largest number is: " + num3);
//        } else {
//            System.out.println("You entered the same numbers!");
//        }

        // Method 2

//        int max = num1;
//
//        if (num2 > max){
//            max = num2;
//        }
//        if (num3 > max){
//            max = num3;
//        }
//        System.out.println("The largest number is : " + max);


        // Method 3

        int max = Math.max(num3, Math.max(num1, num2));
        System.out.println("Largest num is : " + max);
    }
}