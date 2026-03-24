import java.util.Scanner;

public class if1 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

        System.out.print("Ingrese primer numero: ");
        int x = sc.nextInt();
        System.out.print("Ingrese segundo numero: ");
        int y = sc.nextInt();
        System.out.print("Ingrese tercer numero: ");
        int z = sc.nextInt();

        if (x >= y && x >= z) {
            System.out.println("El mayor es: " + x);
        } else if (y >= x && y >= z) {
            System.out.println("El mayor es: " + y);
        } else {
            System.out.println("El mayor es: " + z);
        }
    }
    }
}
