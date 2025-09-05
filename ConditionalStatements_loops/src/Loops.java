import java.util.Scanner;


class Loops{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        /*
            Loops: for, while

            Q: print numbers 1-5
         */

//        for (int count = 1; count < 6; count++){
//            System.out.println(count);
//        }

        // while loop

//        System.out.print("Enter a number: ");
//        int lastNum = input.nextInt();
//        int i = 1;
//
//        while(i<=lastNum){
//            System.out.print(i + " ");
//            i+=1;
//        }

        /*
            When to use for-loop and when to use while-loop?
            --> Use for-loop when you know how many times the snippet of code is to be run.
            --> Use while-loop when you dont know the number of times the code to be run.
         */

        /*
            do while loop Syntax:
            do {
                // body
            } while (condition);

        THE DIFFERENCE BETWEEN WHILE AND DO-WHILE LOOP ?
        --> In do-while loop, the loop will execute at-least once, even if the condition is not true.
        --> but in while loop, the loop only executes if the condition is true.
         */

        int n = 1;
        do {
            System.out.print(n);
            n += 1;
        } while(n <= 5);
    }
}