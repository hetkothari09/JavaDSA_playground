import java.util.Scanner;

public class TypeCasting {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // automatic type conversion occurs when both the types are compatible and also when the
        // destination data type is greater than the source data type: float > int
//        float number = input.nextFloat();
//        System.out.println(number);

        // Type casting - compression a bigger number into a smaller type explicitly
//        int num = (int) (67.42f);
//        System.out.println(num);   // will only print the integer value of the float i.e., 67

        int a = 257;
        byte b = (byte) a;
        System.out.println(b);  // since byte can only store 256, thus it will take the remainder between two numbers and return it
        // 257 % 256



    }
}
