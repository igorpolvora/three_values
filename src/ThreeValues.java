import java.util.Locale;
import java.util.Scanner;

public class ThreeValues {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double A, B, C;

        A = sc.nextDouble();
        B = sc.nextDouble();
        C = sc.nextDouble();

        // TRIANGLE
        double triangle = A * C;
        System.out.printf("TRIANGLE = %.3f%n", triangle);

        //CIRCLE
        double circle = Math.PI * Math.pow(C, 2);
        System.out.printf("CIRCLE = %.3f%n", circle);

        //TRAPEZIUS
        double trapezius = ((A + B) * C) / 2;
        System.out.printf("TRAPEZIUS = %.3f%n", trapezius);

        //SQUARE
        double square = B * B;
        System.out.printf("TRAPEZIUS = %.3f%n", square);

        //RECTANGLE
        double rectangle = A * B;
        System.out.printf("RECTANGLE = %.3f%n", rectangle);

    }

}
