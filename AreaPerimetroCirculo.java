import java.util.Scanner;

public class AreaPerimetroCirculo {

    public static double calcularArea(double radio) {
        return Math.PI * radio * radio;
    }

    public static double calcularPerimetro(double radio) {
        return 2 * Math.PI * radio;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingresa el radio del circulo: ");
        double radio = teclado.nextDouble();

        if (radio < 0) {
            System.out.println("El radio no puede ser negativo.");
        } else {
            double area = calcularArea(radio);
            double perimetro = calcularPerimetro(radio);

            System.out.printf("Area del circulo: %.4f%n", area);
            System.out.printf("Perimetro del circulo: %.4f%n", perimetro);
        }

        teclado.close();
    }
}
