import java.util.Scanner;


class CaseCheck {
    public static void main (String [] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a word: ");

        /*
            next() - takes a word as an input
            trim() - removes leading and proceeding blank spaces
            charAt() - returns the character at specified index
         */
        char alphabet = input.next().trim().charAt(0);

        if (alphabet >= 'a' && alphabet <= 'z'){
            System.out.println("It is a lower case character!");
        }
        else {
            System.out.println("It is an upper case character!");
        }
    }
}