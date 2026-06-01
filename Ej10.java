public class Ej10 {
    public static void main(String[] args) {
        String texto = "Java123Programacion456";

        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);

            if (Character.isDigit(c)) continue;
            System.out.print(c);
        }
    }
}