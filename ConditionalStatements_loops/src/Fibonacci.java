import java.util.Scanner;

class Fibonacci {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the nth number: ");
        int c = input.nextInt();
        int a = 0;
        int b = 1;
        System.out.print(a + " " + b + " ");
        for(int i = 1; i<=c; i++){
            int temp = b;             // stores the previous value of b
            b = b + a;                // adds values of a and b
            a = temp;                 // a gets old value of b i.e., the prev number in the sequence
            System.out.print(b + " ");
        }

    }
}