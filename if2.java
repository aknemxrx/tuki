import java.util.Scanner;

public class if2 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

        System.out.print("Ingrese su nota (0-100): ");
        int nota = sc.nextInt();

        if (nota >= 90) {
            System.out.println("Excelente");
        } else if (nota >= 70) {
            System.out.println("Bueno");
        } else if (nota >= 50) {
            System.out.println("Regular");
        } else {
            System.out.println("Reprobado");
        }
    }
    }
}
