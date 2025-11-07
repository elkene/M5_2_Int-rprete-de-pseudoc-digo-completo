import java.util.ArrayList;

public class PseudoInterprete {
    SymbolTable ts;

    public PseudoInterprete(SymbolTable ts) {
        this.ts = ts;
    }

    public void interpretar(ArrayList<Tupla> tuplas) {
        // Verificar si la lista está vacía
        if (tuplas == null || tuplas.isEmpty()) {
            System.out.println("Error: No hay tuplas para ejecutar. El programa está vacío.");
            return;
        }

        int indiceTupla = 0;
        int maxIteraciones = 1000; // Prevención de bucles infinitos
        int iteracion = 0;

        do {
            // Verificar límites del índice
            if (indiceTupla < 0 || indiceTupla >= tuplas.size()) {
                System.out.println("Error: Índice de tupla fuera de rango: " + indiceTupla);
                System.out.println("Límites válidos: 0 a " + (tuplas.size() - 1));
                break;
            }

            // Prevención de bucles infinitos
            if (iteracion++ > maxIteraciones) {
                System.out.println("Error: Se excedió el número máximo de iteraciones. Posible bucle infinito.");
                break;
            }

            // Obtener y ejecutar la tupla actual
            Tupla t = tuplas.get(indiceTupla);
            System.out.println("Ejecutando tupla en índice: " + indiceTupla + " - Tipo: " + t.getClass().getSimpleName());

            // Ejecutar y obtener siguiente índice
            indiceTupla = t.ejecutar(ts);

            // Verificar si la siguiente tupla es FinPrograma
            if (indiceTupla >= 0 && indiceTupla < tuplas.size()) {
                Tupla siguiente = tuplas.get(indiceTupla);
                if (siguiente instanceof FinPrograma) {
                    System.out.println("Programa finalizado correctamente.");
                    break;
                }
            }

        } while (indiceTupla >= 0 && indiceTupla < tuplas.size());

        System.out.println("Ejecución completada. Total de iteraciones: " + iteracion);
    }
}