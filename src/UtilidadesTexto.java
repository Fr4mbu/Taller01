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

    //metodo2
    public static int contarVocales(String frase) {
        frase = frase.toLowerCase();
        int contador = 0;
        for (int i = 0; i < frase.length(); i++) {
            char letra = frase.charAt(i);
            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
                contador++;
            }
        }
        return contador;
    }

    //metodo3
    public static String encriptarTexto(String frase) {
        frase = frase.toLowerCase();
        frase = frase.replace("a", "@");
        frase = frase.replace("e", "&");
        frase = frase.replace("i", "!");
        frase = frase.replace("o", "*");
        frase = frase.replace("u", "#");
        return frase;
    }

    //metodo4
    public static String desencriptarTexto(String frase) {
        frase = frase.toLowerCase();
        frase = frase.replace("@", "a");
        frase = frase.replace("&", "e");
        frase = frase.replace("!", "i");
        frase = frase.replace("*", "o");
        frase = frase.replace("#", "u");
        return frase;
    }

    public static void mostrarMenu() {
        System.out.println("\n Menu");
        System.out.println("1. Verificar si una frase es Reves-Derecho");
        System.out.println("2. Contar vocales en una frase");
        System.out.println("3. Encriptar una frase");
        System.out.println("4. Desencriptar una frase");
        System.out.println("5. Salir");
        System.out.print("Elija una opcion: ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 5) {
            mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine();

            if (opcion == 1) {
                System.out.print("Ingrese una frase: ");
                String frase = scanner.nextLine();
                boolean resultado = esRevesDerecho(frase);
                System.out.println("¿Es Reves-Derecho?: " + resultado);
            } else if (opcion == 2) {
                System.out.print("Ingrese una frase: ");
                String frase = scanner.nextLine();
                int cantidad = contarVocales(frase);
                System.out.println("Cantidad de vocales: " + cantidad);
            } else if (opcion == 3) {
                System.out.print("Ingrese una frase: ");
                String frase = scanner.nextLine();
                String encriptada = encriptarTexto(frase);
                System.out.println("Texto encriptado: " + encriptada);
            } else if (opcion == 4) {
                System.out.print("Ingrese una frase encriptada: ");
                String frase = scanner.nextLine();
                String desencriptada = desencriptarTexto(frase);
                System.out.println("Texto desencriptado: " + desencriptada);
            } else if (opcion == 5) {
                System.out.println("Saliendo...");
            } else {
                System.out.println("Opcion invalida, intente otra vez");
            }
        }

        scanner.close();
    }
}





