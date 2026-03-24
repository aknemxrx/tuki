import java.util.Scanner;
public class switch1 {
    public static void main(String[] args) {
        try(Scanner sc= new Scanner(System.in)){
        System.out.println("Ingrese el número de la semana (1-7): ");
        int day = sc.nextInt();
        switch (day) {
            case 1 -> System.out.println("Lunes");
            case 2 -> System.out.println("Martes");
            case 3 -> System.out.println("Miércoles");
            case 4 -> System.out.println("Jueves");
            case 5 -> System.out.println("Viernes");
            case 6 -> System.out.println("Sábado");
            case 7 -> System.out.println("Domingo");
            default -> System.out.println("Número de día inválido");
        };
    }
}
}