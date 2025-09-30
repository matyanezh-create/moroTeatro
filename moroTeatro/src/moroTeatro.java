import java.util.ArrayList;
import java.util.Scanner;

public class moroTeatro {
    
    // Variables estáticas (estadísticas globales)
    static int totalEntradasVendidas = 0;
    static double ingresosTotales = 0;
    static int totalVentas = 0;

    // Variables de instancia (almacenan datos persistentes)
    static ArrayList<String> ubicaciones = new ArrayList<>();
    static ArrayList<Double> costosFinales = new ArrayList<>();
    static ArrayList<Double> descuentosAplicados = new ArrayList<>();

    // Constantes
    static final String NOMBRE_TEATRO = "Teatro Moro";
    static final int CAPACIDAD_SALA = 100;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcion) {
                case 1:
                    venderEntrada(scanner);
                    break;
                case 2:
                    mostrarResumenVentas();
                    break;
                case 3:
                    generarBoletas();
                    break;
                case 4:
                    mostrarIngresosTotales();
                    break;
                case 5:
                    System.out.println("Gracias por su compra. ¡Vuelva pronto!");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 5);

        scanner.close();
    }

    // Menú interactivo
    public static void mostrarMenu() {
        System.out.println("\n--- Bienvenido al " + NOMBRE_TEATRO + " ---");
        System.out.println("1. Venta de entradas");
        System.out.println("2. Visualizar resumen de ventas");
        System.out.println("3. Generar boleta");
        System.out.println("4. Calcular ingresos totales");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
    }

    // Venta de entradas
    public static void venderEntrada(Scanner scanner) {
        if (totalEntradasVendidas >= CAPACIDAD_SALA) {
            System.out.println("No hay entradas disponibles.");
            return;
        }

        System.out.print("Seleccione ubicación (VIP / Platea / Balcón): ");
        String ubicacion = scanner.nextLine().toUpperCase();

        double precioBase = 0;

        switch (ubicacion) {
            case "VIP":
                precioBase = 20000;
                break;
            case "PLATEA":
                precioBase = 15000;
                break;
            case "BALCÓN":
                precioBase = 10000;
                break;
            default:
                System.out.println("Ubicación inválida.");
                return;
        }

        System.out.print("¿Es estudiante? (s/n): ");
        String estudiante = scanner.nextLine();
        System.out.print("¿Es persona de la tercera edad? (s/n): ");
        String terceraEdad = scanner.nextLine();

        double descuento = 0;

        if (terceraEdad.equalsIgnoreCase("s")) {
            descuento = 0.15;
        } else if (estudiante.equalsIgnoreCase("s")) {
            descuento = 0.10;
        }

        double montoDescuento = precioBase * descuento;
        double precioFinal = precioBase - montoDescuento;

        // Guardar información
        ubicaciones.add(ubicacion);
        descuentosAplicados.add(montoDescuento);
        costosFinales.add(precioFinal);

        totalEntradasVendidas++;
        ingresosTotales += precioFinal;
        totalVentas++;

        System.out.println("Entrada vendida exitosamente.");
    }

    // Mostrar resumen de ventas
    public static void mostrarResumenVentas() {
        System.out.println("\n--- Resumen de Ventas ---");
        for (int i = 0; i < ubicaciones.size(); i++) {
            System.out.println("Venta #" + (i + 1));
            System.out.println("Ubicación: " + ubicaciones.get(i));
            System.out.println("Descuento aplicado: $" + descuentosAplicados.get(i));
            System.out.println("Costo final: $" + costosFinales.get(i));
            System.out.println("---------------------------");
        }

        if (ubicaciones.isEmpty()) {
            System.out.println("Aún no hay ventas registradas.");
        }
    }

    // Generar boletas
    public static void generarBoletas() {
        System.out.println("\n--- Boletas ---");
        for (int i = 0; i < ubicaciones.size(); i++) {
            String ubicacion = ubicaciones.get(i);
            double descuento = descuentosAplicados.get(i);
            double costoFinal = costosFinales.get(i);
            double precioBase = costoFinal + descuento;

            System.out.println("=================================");
            System.out.println("         " + NOMBRE_TEATRO);
            System.out.println("         BOLETA DE VENTA");
            System.out.println("Ubicación: " + ubicacion);
            System.out.println("Precio base: $" + precioBase);
            System.out.println("Descuento aplicado: $" + descuento);
            System.out.println("Total a pagar: $" + costoFinal);
            System.out.println("¡Gracias por su compra!");
            System.out.println("=================================\n");
        }

        if (ubicaciones.isEmpty()) {
            System.out.println("No hay boletas disponibles.");
        }
    }

    // Mostrar ingresos totales
    public static void mostrarIngresosTotales() {
        System.out.println("\nIngresos totales: $" + ingresosTotales);
        System.out.println("Total de entradas vendidas: " + totalEntradasVendidas);
    }
}
