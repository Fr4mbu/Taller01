import java.util.Scanner;

public class UtilidadesTexto {

    //metodo1
    public static boolean esRevesDerecho(String frase) {
        frase = frase.toLowerCase();
        frase = frase.replace(" ", "");
        String invertida = "";
        for (int i = frase.length() - 1; i >= 0; i--) {
            invertida = invertida + frase.charAt(i);
        }
        return frase.equals(invertida);
    }

    public static void mostrarMenu(){
        System.out.println("MENU");
        System.out.println("1. Verificar si una frase es Reves-Derecho ");
        System.out.println("2. Contar vocales en una frase");
        System.out.println("3. Encriptar una frase");
        System.out.println("4. Desencriptar una frase");
        System.out.println("5. Salir");
        System.out.print("Elija una opcion: ");
    }

    public static void main (String [] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;
        while (opcion != 5) {
            mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine();

            if (opcion == 1) {
                System.out.println("Ingrese una frase: ");
            } else if (opcion == 2) {
                System.out.println("Contador de vocales en una frase: ");
            } else if (opcion == 3) {
                System.out.println("Encriptar una frase: ");
            } else if (opcion == 4) {
                System.out.println("Desencriptar una frase: ");
            } else if (opcion == 5) {
                System.out.println("Saliendo...");
            }
        }
        scanner.close();
    }




}




































