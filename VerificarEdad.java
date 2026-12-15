import java.util.Scanner;

public class VerificarEdad {

    public static boolean puedeVotar(int edad) {
        return edad >= 18;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingresa tu edad: ");
        int edad = teclado.nextInt();

        if (edad < 0) {
            System.out.println("La edad no puede ser negativa.");
        } else if (puedeVotar(edad)) {
            System.out.println("Puede votar: true");
            System.out.println("La persona cumple con la edad minima de 18 anos.");
        } else {
            System.out.println("Puede votar: false");
            System.out.println("La persona aun no cumple 18 anos.");
        }

        teclado.close();
    }
}
