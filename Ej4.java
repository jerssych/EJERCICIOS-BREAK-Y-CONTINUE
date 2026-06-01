import java.util.Scanner;

public class Ej4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int edad;

        while (true) {
            System.out.print("Ingrese edad válida (0-120): ");
            edad = sc.nextInt();

            if (edad < 0 || edad > 120) {
                System.out.println("Edad inválida.");
                continue;
            }
            break;
        }

        System.out.println("Edad aceptada: " + edad);
    }
}
