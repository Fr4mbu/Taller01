import java.util.Scanner;

public class UtilidadesTexto {

    public static void mostrarMenu(){
        System.out.println("MENU");
        System.out.println("1. Verificar si una frase es Reves-Derecho ");
        System.out.println("2. Contar vocales en una frase");
        System.out.println("3. Encriptar una frase");
        System.out.println("4. Desencriptar una frase");
        System.out.println("5. Salir");
        System.out.print("Elija una opcion: ");
    }

    public static void main (String [] args){
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;
        while (opcion != 5){
            mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine();

            if (opcion == 1){
                System.out.println("Verificar si una frase es Reves-Derecho: ");
            }
            else if (opcion == 2){
                System.out.println("Contador de vocales en una frase: ");
            }
            else if (opcion == 3) {
                System.out.println("Encriptar una frase: ");
            }
            else if (opcion == 4) {
                System.out.println("Desencriptar una frase: ");
            }
            else if (opcion == 5) {
                System.out.println("Saliendo...");
            }
            scanner.close();
        }
            }

        }
}










}


























