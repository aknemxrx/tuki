import java.util.Scanner;

public class if3 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

        System.out.print("Lado 1: ");
        int a = sc.nextInt();
        System.out.print("Lado 2: ");
        int b = sc.nextInt();
        System.out.print("Lado 3: ");
        int c = sc.nextInt();

        if (a == b && b == c) {
            System.out.println("Triangulo equilatero");
        } else if (a == b || a == c || b == c) {
            System.out.println("Triangulo isosceles");
        } else {
            System.out.println("Triangulo escaleno");
        }
    }
    }
}
