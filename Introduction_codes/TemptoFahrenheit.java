import java.util.Scanner;

public class TemptoFahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the temperature in Celcius(C): ");
        float temp = input.nextFloat();
        float result = (temp * 9/5) + 32;
        System.out.println(result);
    }
}
