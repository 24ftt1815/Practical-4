import java.util.Scanner;

public class AreaOfTriangleGeometry {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter three coordinates for a triangle: ");
        int x1 = input.nextInt();
        int y1 = input.nextInt();
        int x2 = input.nextInt();
        int y2 = input.nextInt();
        int x3 = input.nextInt();
        int y3 = input.nextInt();

        double side1 = Math.sqrt(Math.pow((x2-x1), 2) + Math.pow((y2-y1), 2));
        double side2 = Math.sqrt(Math.pow((x3-x2), 2) + Math.pow((y3-y2), 2));
        double side3 = Math.sqrt(Math.pow((x1-x3), 2) + Math.pow((y1-y3), 2));

        double s = (side1 + side2 + side3)/2;

        double area = Math.sqrt(s * (s-side1) * (s-side2) * (s-side3));

        System.out.printf("The area of the triangle is %.1f", area);

    }
}
