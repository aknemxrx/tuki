import java.util.Scanner;
public class switch3 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)){

        System.out.println("--- CALCULADORA ---");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");
        System.out.print("Elige una opcion: ");

        int x = sc.nextInt();

        System.out.print("Ingrese primer numero: ");
        int a = sc.nextInt();
        System.out.print("Ingrese segundo numero: ");
        int b = sc.nextInt();

        switch (x) {

            case 1 -> System.out.println("Resultado: " + (a + b));

            case 2 ->System.out.println("Resultado: " + (a - b));

            case 3 ->System.out.println("Resultado: " + (a * b));

            case 4 -> System.out.println("Resultado: " + (a / b));
            
            default ->System.out.println("Opcion invalida ");
        }
    }
    }
}