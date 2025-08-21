import java.util.InputMismatchException;
import java.util.Scanner;
//Codigo Mejorado Con Gemini
/**
 * Clase que representa una calculadora simple con operaciones básicas.
 * El nombre de la clase está en singular y sigue la convención PascalCase.
 */
public class Calculadora {

    // El Scanner se declara como final porque no se volverá a asignar.
    // Es privado para que no sea accesible desde fuera de la clase.
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        // Usamos un bucle do-while que es ideal para menús,
        // ya que garantiza que se muestre al menos una vez.
        do {
            mostrarMenu();
            opcion = leerOpcion();

            // Solo procesamos las operaciones si la opción no es la de salir.
            if (opcion >= 1 && opcion <= 4) {
                procesarOperacion(opcion);
            } else if (opcion == 5) {
                System.out.println("¡Hasta luego! Gracias por usar la calculadora.");
            } else {
                System.out.println("Opción no válida. Por favor, intente de nuevo.");
            }
            System.out.println(); // Línea en blanco para separar iteraciones

        } while (opcion != 5);

        // Buena práctica: cerrar los recursos que abrimos.
        scanner.close();
    }

    /**
     * Muestra el menú de opciones al usuario.
     * Separar la lógica de la interfaz de usuario mejora la claridad.
     */
    private static void mostrarMenu() {
        System.out.println("--- Calculadora Básica ---");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
    }

    /**
     * Lee y valida la opción numérica del usuario.
     * @return La opción seleccionada por el usuario, o -1 si la entrada es inválida.
     */
    private static int leerOpcion() {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.next(); // Limpiamos el buffer del scanner para evitar un bucle infinito.
            return -1; // Retornamos un valor inválido para que el menú principal lo maneje.
        }
    }

    /**
     * Centraliza la solicitud de los dos operandos al usuario.
     * Evita la repetición de código (principio DRY).
     * @return Un arreglo de doubles con los dos números.
     */
    private static double[] solicitarOperandos() {
        double[] operandos = new double[2];
        System.out.print("Ingrese el primer número: ");
        operandos[0] = leerDouble();
        System.out.print("Ingrese el segundo número: ");
        operandos[1] = leerDouble();
        return operandos;
    }

    /**
     * Lee un número de tipo double del usuario, con manejo de errores.
     * @return El número ingresado.
     */
    private static double leerDouble() {
        while (true) {
            try {
                return scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.print("Entrada inválida. Por favor, ingrese un número: ");
                scanner.next(); // Limpiar buffer
            }
        }
    }

    /**
     * Dirige el flujo del programa a la operación matemática correcta.
     * @param opcion La operación a realizar (1-4).
     */
    private static void procesarOperacion(int opcion) {
        double[] numeros = solicitarOperandos();
        double num1 = numeros[0];
        double num2 = numeros[1];
        double resultado = 0;

        switch (opcion) {
            case 1: // Sumar
                resultado = num1 + num2;
                System.out.println("El resultado de la suma es: " + resultado);
                break;
            case 2: // Restar
                resultado = num1 - num2;
                System.out.println("El resultado de la resta es: " + resultado);
                break;
            case 3: // Multiplicar
                resultado = num1 * num2;
                System.out.println("El resultado de la multiplicación es: " + resultado);
                break;
            case 4: // Dividir
                // Validamos la división por cero para evitar errores en tiempo de ejecución.
                if (num2 != 0) {
                    resultado = num1 / num2;
                    System.out.println("El resultado de la división es: " + resultado);
                } else {
                    System.out.println("Error: No se puede dividir por cero.");
                }
                break;
        }
    }
}