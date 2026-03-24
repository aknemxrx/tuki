import java.util.Scanner;

public class while_eje3 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int x = -1;
            int y = 0;

        while (x != 0) {
            System.out.print("Ingrese un numero (0 para salir): ");
            x = sc.nextInt();
            y = y + x;
        }

        System.out.println("La suma total es: " + y);
            }
        }
}