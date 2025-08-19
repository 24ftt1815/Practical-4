import java.util.Scanner;

public class MathQuiz {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double num = Math.random() * 100;
        // num = (int) (num*100);
        // num = num/100;
        int numb = (int) num;
        
        double num2 = Math.random() * 100;
        // num2 = (int) (num2*100);
        // num2 = num2/100; 
        int numb2 = (int) num2;

        int total = numb + numb2;
        System.out.println("What is "+ numb+ " + "+ numb2+ " ?");  
        int totalInput = input.nextInt();

        boolean totalAns = (totalInput == total);
        System.out.println(numb+ " + "+ numb2+ " = "+ total+ " is "+ totalAns);



        int totalMod = numb % numb2;
        System.out.println("\n\nwhat is "+ numb+ " % "+ numb2+ "?");
        int modulusInp =input.nextInt();

        boolean modulusAns = (modulusInp == totalMod);
        System.out.println(numb+ " % "+ numb2+ " = "+ totalMod+ " is "+ modulusAns);

    }
}