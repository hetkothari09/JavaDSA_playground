import java.util.Scanner;

public class Inputs {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your roll no : ");
        int rollno = input.nextInt();
        System.out.println("Your roll no is : " + rollno);

        // this will only take the first word from the sentence as a string
//        String name = input.next();
//        System.out.println("Your name is : " + name);

        // this will take the whole sentence as the input
//        String fullname = input.nextLine();
//        System.out.println("Your full name is : " + fullname);

        // used for taking float as an input
//        float marks = input.nextFloat();
//        System.out.println("Your marks are : " + marks);







    }
}
