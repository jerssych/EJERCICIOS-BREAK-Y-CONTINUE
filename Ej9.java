import java.util.Scanner;

public class Ej9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String claveCorrecta = "1234";

        for (int i = 1; i <= 3; i++) {
            System.out.print("Ingrese clave: ");
            String clave = sc.nextLine();

            if (clave.equals(claveCorrecta)) {
                System.out.println("Acceso concedido.");
                break;
            } else {
                System.out.println("Incorrecto.");
            }

            if (i == 3) {
                System.out.println("Intentos agotados.");
            }
        }
    }
}