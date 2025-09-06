import java.util.Scanner;

class FruitSwitchCase {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        /*
            String a = 'mango';
            String b = 'mango';

            System.out.println(a == b);
            --> this will give true

            if you have multiple cases to check, then if-else ladder is very repetitive
            so we can use switch case for that problem.
         */

        System.out.print("Enter your favorite fruit: ");
        String fruit = input.next();

//        if (fruit.equals("mango")){
//            System.out.println("King of Fruits");
//        }
//        if (fruit.equals("apple")){
//            System.out.println("Keeps the doctor away");
//        }

        // using switch case

        switch (fruit.toLowerCase()) {
            case "mango" -> System.out.println("King of Fruits!");
            case "apple" -> System.out.println("Keeps the doctor away!");
            case "banana" -> System.out.println("Sweet yellow fruit");
            case "cherry" -> System.out.println("Always on top of a cake!");
            default -> System.out.println("All fruits are healthy!");
        }


    }
}