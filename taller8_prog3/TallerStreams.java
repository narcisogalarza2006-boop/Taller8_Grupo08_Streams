import java.util.*;
import java.util.stream.*;

/**
 * Taller 8 — Streams API: total de cosecha por provincia.
 *
 * Pipeline:
 *   1. Obtener la lista de cosechas.
 *   2. Agrupar por provincia y sumar los kg con groupingBy + summingDouble.
 *   3. Ordenar de mayor a menor kg.
 *   4. Imprimir el resultado.
 *
 * Grupo 08 — Programación 3 (4SC) — UAE 2026-2027
 */
public class TallerStreams {

    public static void main(String[] args) {

        List<Cosecha> cosechas = DatosCosechas.obtener();

        System.out.println("=== Total de cosecha por provincia (kg) ===");
        System.out.println("-------------------------------------------");

        cosechas.stream()
                .collect(
                    // groupingBy: agrupa por provincia
                    // summingDouble: suma los kg de cada grupo
                    Collectors.groupingBy(
                        Cosecha::provincia,
                        Collectors.summingDouble(Cosecha::kg)
                    )
                )
                .entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .forEach(e ->
                    System.out.printf("%-15s -> %,.0f kg%n",
                                      e.getKey(), e.getValue())
                );

        System.out.println("-------------------------------------------");

        // Verificación: suma total debe ser 18 000 kg
        double total = cosechas.stream()
                               .mapToDouble(Cosecha::kg)
                               .sum();
        System.out.printf("Total general     -> %,.0f kg%n", total);
    }
}
