import java.util.Scanner;

public class ReverseOfInteger {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter an integer between 100 and 999: ");

        int integer = input.nextInt();

        int reverse1 = integer%10;
        int reverse2 = integer/10;
        int reverse3 = reverse2%10;
        int reverse4 = reverse2/10;

        System.out.println(" The reverse of "+ integer+ " is "+ reverse1 + reverse3 + reverse4);
    }
}
