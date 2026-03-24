import java.util.Scanner;

public class while_eje2{
    public static void main(String[] args) {
        try (Scanner sc= new Scanner(System.in)){
            System.out.println("Hola!, ingrese un numero para seleccionar que es lo que quiere comer: ");
            System.out.println("1. Pizza");
            System.out.println("2. Hamburguesa");
            System.out.println("3. Ensalada");
            System.out.println("4. Sopa");
            System.out.println("5. Pasta");
            int x = sc.nextInt();
            while (x<1 || x>5) {
                System.out.println("Opcion no valida, por favor ingrese un numero del 1 al 5: ");
                x = sc.nextInt();
                if (x>=1 && x<=5) {
                    System.out.println("Opcion seleccionada: " + x);
                }
            }
        }
    }
}