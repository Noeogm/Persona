import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        operations op = new operations();
        Scanner x = new Scanner(System.in);

        System.out.println("Calculadora básica");

        int y = 0;

        while (y != 5) {
            System.out.println("\nSeleccione una opción:");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. Salir");
            System.out.print("Opción: ");
            y = x.nextInt();

            if (y >= 1 && y <= 4) {
                System.out.print("Ingrese el primer valor: ");
                double n1 = x.nextDouble();
                System.out.print("Ingrese el segundo valor: ");
                double n2 = x.nextDouble();

                double resultado = 0;

                switch (y) {
                    case 1:
                        resultado = op.add(n1, n2);
                        System.out.print("El resultado de la suma es: ");
                        break;
                    case 2:
                        resultado = op.substract(n1, n2);
                        System.out.print("El resultado de la resta es: ");
                        break;
                    case 3:
                        resultado = op.multiply(n1, n2);
                        System.out.print("El resultado de la multiplicación es: ");
                        break;
                    case 4:
                        if (n2 == 0) {
                            System.out.println("No se puede dividir por cero.");
                            continue;
                        }
                        resultado = op.divide(n1, n2);
                        System.out.print("El resultado de la división es: ");
                        break;
                }

                // Mostrar resultado sin decimales si es entero
                if (resultado == Math.floor(resultado)) {
                    System.out.println((int) resultado);
                } else {
                    System.out.println(resultado);
                }

            } else if (y == 5) {
                System.out.println("SALIENDO DEL PROGRAMA...");
            } else {
                System.out.println("El código ingresado es incorrecto.");
            }
        }
    }
}