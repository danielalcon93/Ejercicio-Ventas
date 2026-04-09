import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Main {

    static void main() {

        List<Venta> ventas = new ArrayList<>();

        ventas.add(new Venta(1, "Auriculares", "Electrónica", "España", 2, 49.99, LocalDate.of(2025, 11, 20), MetodoPago.TARJETA));
        ventas.add(new Venta(2, "Camiseta", "Ropa", "Francia", 1, 19.95, LocalDate.of(2025, 10, 5), MetodoPago.BIZUM));
        ventas.add(new Venta(3, "Portátil", "Electrónica", "España", 1, 899.99, LocalDate.of(2025, 9, 15), MetodoPago.TRANSFERENCIA));
        ventas.add(new Venta(4, "Zapatillas", "Ropa", "Italia", 2, 59.99, LocalDate.of(2025, 8, 10), MetodoPago.TARJETA));
        ventas.add(new Venta(5, "Ratón", "Electrónica", "Alemania", 3, 25.50, LocalDate.of(2025, 7, 1), MetodoPago.BIZUM));
        ventas.add(new Venta(6, "Teclado", "Electrónica", "España", 1, 75.00, LocalDate.of(2025, 6, 18), MetodoPago.TARJETA));
        ventas.add(new Venta(7, "Sudadera", "Ropa", "España", 2, 35.00, LocalDate.of(2025, 5, 22), MetodoPago.TRANSFERENCIA));
        ventas.add(new Venta(8, "Monitor", "Electrónica", "Francia", 1, 199.99, LocalDate.of(2025, 4, 30), MetodoPago.TARJETA));
        ventas.add(new Venta(9, "Tablet", "Electrónica", "Italia", 1, 299.99, LocalDate.of(2025, 3, 12), MetodoPago.BIZUM));
        ventas.add(new Venta(10, "Chaqueta", "Ropa", "España", 1, 89.99, LocalDate.of(2025, 2, 5), MetodoPago.TARJETA));
        ventas.add(new Venta(11, "Altavoz", "Electrónica", "Alemania", 2, 120.00, LocalDate.of(2025, 1, 25), MetodoPago.TRANSFERENCIA));
        ventas.add(new Venta(12, "Gorra", "Ropa", "España", 3, 15.00, LocalDate.of(2025, 1, 10), MetodoPago.BIZUM));


        /* Consultas */

        //1. Ventas con importe total > 100€
        IO.println("-------------------------------------------");
        ventas.stream()
                .filter(v -> v.getPrecioUnitario() > 100)
                .sorted(Comparator.comparing(Venta::getTotalLinea).reversed())
                .forEach(System.out::println);


        //2. Ventas de la categoría "Electrónica"
        IO.println("-------------------------------------------");
        ventas.stream()
                .filter(v -> v.getCategoria().equals("Electrónica"))
                .sorted(Comparator.comparing(Venta::getFecha))
                .forEach(System.out::println);


        //3. Productos distintos vendidos
        IO.println("-------------------------------------------");
        ventas.stream()
                .map(Venta::getProducto)
                .distinct()
                .sorted()
                .forEach(System.out::println);


        //4. Primera venta registrada de España
        IO.println("------------------------------------------");
        ventas.stream()
                .filter(v -> v.getPais().equals("España"))
                .sorted(Comparator.comparing(Venta::getFecha))
                .limit(1)
                .forEach(System.out::println);


        //5. Top 10 ventas por importe total
        IO.println("------------------------------------------");
        ventas.stream()
                .sorted(Comparator.comparing(Venta::getTotalLinea).reversed())
                .limit(10)
                .forEach(System.out::println);


        //6. Facturación total
        IO.println("-----------------------------------------");
        double facturacion = ventas.stream()
                .mapToDouble(Venta::getTotalLinea)
                .sum();
                IO.println("Total de facturación: " + facturacion + " €");


        //7.  Estadísticas del precio unitario
        IO.println("-----------------------------------------");
        DoubleSummaryStatistics stats = ventas.stream()
                .mapToDouble(Venta::getPrecioUnitario)
                .summaryStatistics();

        IO.println("Media: " + stats.getAverage());
        IO.println("Min: " + stats.getMin());
        IO.println("Max: " + stats.getMax());
        IO.println("Total: " + stats.getCount());


        //8. Número de ventas por categoría
        IO.println("-----------------------------------------");
        Map<String, Long> estadisticas = ventas.stream()
                .collect(Collectors.groupingBy(Venta::getCategoria,
                        Collectors.counting()));
        estadisticas.forEach((key, value) -> IO.println(key + ": " + value));


        //9. Facturación total por país
        IO.println("-----------------------------------------");
        Map<String, Double> resultado = ventas.stream()
                .collect(Collectors.groupingBy(Venta::getPais,
                        Collectors.summingDouble(Venta::getTotalLinea)));
        resultado.forEach((key, value) -> IO.println(key + ": " + value + " €"));


        //10. Número de ventas por metodo de pago
        IO.println("----------------------------------------");
        Map<MetodoPago, Long> forma = ventas.stream()
                .collect(Collectors.groupingBy(Venta::getMetodoPago,
                        Collectors.counting()));
        forma.forEach((key, value) -> IO.println(key + ": " + value));


        //11. Facturación por categoría
        IO.println("-----------------------------------------");
        Map<String, Double> resultado2 = ventas.stream()
                .collect(Collectors.groupingBy(Venta::getCategoria,
                        Collectors.summingDouble(Venta::getTotalLinea)));
        resultado2.forEach((key, value) -> IO.println(key + ": " + value + " €"));


        //12. Ventas agrupadas por mes (1–12)
        IO.println("----------------------------------------");
        Map<Integer, Long> ventasPorMes = ventas.stream()
                .collect(Collectors.groupingBy(
                        v -> v.getFecha().getMonthValue(),
                        Collectors.counting()));
        ventasPorMes.forEach((key, value) -> IO.println(key + ": " + value));

        //13. Categoría con más unidades vendidas
        IO.println("--------------------------------------");
        ventas.stream()
                .collect(Collectors.groupingBy(
                        Venta::getCategoria,
                        Collectors.summingInt(Venta::getCantidad)))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .ifPresent(e -> IO.println("TOP: " + e.getKey() + " -> " + e.getValue()));

        //14. ¿Todas las ventas con BIZUM son < 200€?
        IO.println("--------------------------------------");
        boolean todasBizumMenor200 = ventas.stream()
                .filter(v -> v.getMetodoPago() == MetodoPago.BIZUM)
                .allMatch(v -> v.getTotalLinea() < 200);

        IO.println("¿Todas las de BIZUM < 200€? " + todasBizumMenor200);

    }

}
