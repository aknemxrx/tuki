import java.util.Scanner;

public class while_eje1{
    public static void main(String[] args) {
        try (Scanner sc= new Scanner(System.in)){
            System.out.println("Ingrese un numero: ");
            int y = sc.nextInt();
            int x = 1;
            while (x <= y) {
                System.out.println(x);
                x++;
            }
        }
    }
}