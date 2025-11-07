import java.util.ArrayList;

public class PseudoGenerator {
    private ArrayList<Tupla> tuplas = new ArrayList<>();
    private ArrayList<Token> tokens;
    private int indiceToken = 0;

    public PseudoGenerator(ArrayList<Token> tokens) {
        this.tokens = tokens;
    }

    // MÉTODO PRINCIPAL CORREGIDO
    public void generarTuplas() {
        while (indiceToken < tokens.size()) {
            Token tokenActual = tokens.get(indiceToken);
            String tipoToken = tokenActual.getTipo().getNombre();

            // Usar if-else en lugar de switch
            if (tipoToken.equals(TipoToken.VARIABLE)) {
                if (indiceToken + 1 < tokens.size() &&
                        tokens.get(indiceToken + 1).getTipo().getNombre().equals(TipoToken.IGUAL)) {
                    generarAsignacion();
                }
            }
            else if (tipoToken.equals(TipoToken.LEER)) {
                generarLeer();
            }
            else if (tipoToken.equals(TipoToken.ESCRIBIR)) {
                generarEscribir();
            }
            else if (tipoToken.equals(TipoToken.SI)) {
                generarSi();
            }
            else if (tipoToken.equals(TipoToken.MIENTRAS)) {
                generarMientras();
            }
            else if (tipoToken.equals(TipoToken.FINPROGRAMA)) {
                crearTuplaFinPrograma();
                indiceToken++;
                return;
            }

            indiceToken++;
        }
    }

    private void generarAsignacion() {
        // Asignación simple: variable = valor
        if (indiceToken + 3 < tokens.size()) {
            crearTuplaAsignacion(indiceToken, indiceToken + 3);
            indiceToken += 3; // Salta: variable, =, valor
        }
        // Asignación con operación: variable = valor op valor
        else if (indiceToken + 5 < tokens.size()) {
            crearTuplaAsignacion(indiceToken, indiceToken + 5);
            indiceToken += 5; // Salta: variable, =, valor, op, valor
        }
    }

    private void generarLeer() {
        if (indiceToken + 1 < tokens.size()) {
            crearTuplaLeer(indiceToken + 1); // El siguiente token es la variable
            indiceToken += 1; // Salta: leer, variable
        }
    }

    private void generarEscribir() {
        // escribir cadena
        if (indiceToken + 1 < tokens.size() &&
                tokens.get(indiceToken + 1).getTipo().getNombre().equals(TipoToken.CADENA)) {
            crearTuplaEscribir(indiceToken + 1, indiceToken + 1);
            indiceToken += 1; // Salta: escribir, cadena
        }
        // escribir cadena, variable
        else if (indiceToken + 3 < tokens.size() &&
                tokens.get(indiceToken + 1).getTipo().getNombre().equals(TipoToken.CADENA) &&
                tokens.get(indiceToken + 2).getTipo().getNombre().equals(TipoToken.COMA)) {
            crearTuplaEscribir(indiceToken + 1, indiceToken + 3);
            indiceToken += 3; // Salta: escribir, cadena, coma, variable
        }
        // escribir variable
        else if (indiceToken + 1 < tokens.size() &&
                tokens.get(indiceToken + 1).getTipo().getNombre().equals(TipoToken.VARIABLE)) {
            crearTuplaEscribir(indiceToken + 1, indiceToken + 1);
            indiceToken += 1; // Salta: escribir, variable
        }
    }

    private void generarSi() {
        // Buscar la comparación: si ( expresión op expresión )
        int inicioComparacion = indiceToken + 1; // Después de "si"
        if (inicioComparacion < tokens.size() &&
                tokens.get(inicioComparacion).getTipo().getNombre().equals(TipoToken.PARENTESISIZQ)) {

            int finComparacion = encontrarFinComparacion(inicioComparacion);
            if (finComparacion != -1) {
                crearTuplaComparacion(inicioComparacion + 1); // +1 para saltar "("
                indiceToken = finComparacion; // Avanza hasta después de ")"
            }
        }
    }

    private void generarMientras() {
        // Similar a SI pero con lógica de bucle
        int inicioComparacion = indiceToken + 1; // Después de "mientras"
        if (inicioComparacion < tokens.size() &&
                tokens.get(inicioComparacion).getTipo().getNombre().equals(TipoToken.PARENTESISIZQ)) {

            int finComparacion = encontrarFinComparacion(inicioComparacion);
            if (finComparacion != -1) {
                crearTuplaComparacion(inicioComparacion + 1); // +1 para saltar "("
                indiceToken = finComparacion; // Avanza hasta después de ")"
            }
        }
    }

    private int encontrarFinComparacion(int inicio) {
        // Busca el cierre de paréntesis correspondiente
        int parentesisCount = 0;
        for (int i = inicio; i < tokens.size(); i++) {
            String tipo = tokens.get(i).getTipo().getNombre();
            if (tipo.equals(TipoToken.PARENTESISIZQ)) {
                parentesisCount++;
            } else if (tipo.equals(TipoToken.PARENTESISDER)) {
                parentesisCount--;
                if (parentesisCount == 0) {
                    return i; // Retorna la posición del ")"
                }
            }
        }
        return -1; // No se encontró el cierre
    }

    // Tus métodos existentes (sin cambios)
    public void crearTuplaAsignacion(int indiceInitial, int indiceFinal) {
        if (indiceFinal - indiceInitial == 3)
            tuplas.add(new Asignacion(tokens.get(indiceInitial),
                    tokens.get(indiceInitial + 2),
                    tuplas.size() + 1, tuplas.size() + 1));
        else if (indiceFinal - indiceInitial == 5)
            tuplas.add(new Asignacion(tokens.get(indiceInitial),
                    tokens.get(indiceInitial + 2),
                    tokens.get(indiceInitial + 3),
                    tokens.get(indiceInitial + 4),
                    tuplas.size() + 1, tuplas.size() + 1));
    }

    public void crearTuplaLeer(int indiceInicial) {
        tuplas.add(new Leer(tokens.get(indiceInicial),
                tuplas.size() + 1, tuplas.size() + 1));
    }

    public void crearTuplaEscribir(int indiceInicial, int indiceFinal) {
        if (indiceFinal - indiceInicial == 1)
            tuplas.add(new Escribir(tokens.get(indiceInicial),
                    tuplas.size() + 1, tuplas.size() + 1));
        else if (indiceFinal - indiceInicial == 3)
            tuplas.add(new Escribir(tokens.get(indiceInicial),
                    tokens.get(indiceInicial + 2), // La variable después de la coma
                    tuplas.size() + 1, tuplas.size() + 1));
    }

    public void crearTuplaComparacion(int indiceInicial) {
        tuplas.add(new Comparacion(tokens.get(indiceInicial),      // valor1
                tokens.get(indiceInicial + 1),  // operador
                tokens.get(indiceInicial + 2),  // valor2
                tuplas.size() + 1, tuplas.size() + 1));
    }

    public void crearTuplaFinPrograma() {
        tuplas.add(new FinPrograma());
    }

    public void conectarSi(int tuplaInicial) {
        int tuplaFinal = tuplas.size() - 1;

        if (tuplaInicial >= tuplas.size() || tuplaInicial >= tuplaFinal)
            return;

        tuplas.get(tuplaInicial).setSaltoFalso(tuplaFinal + 1);
    }

    public void conectarMientras(int tuplaInicial) {
        int tuplaFinal = tuplas.size() - 1;

        if (tuplaInicial >= tuplas.size() || tuplaInicial >= tuplaFinal)
            return;

        tuplas.get(tuplaInicial).setSaltoFalso(tuplaFinal + 1);
        tuplas.get(tuplaFinal).setSaltoVerdadero(tuplaInicial);
        tuplas.get(tuplaFinal).setSaltoFalso(tuplaInicial);

        for (int i = tuplaFinal; i > tuplaInicial; i--) {
            Tupla t = tuplas.get(i);
            if (t instanceof Comparacion && t.getSaltoFalso() == tuplaFinal + 1)
                t.setSaltoFalso(tuplaInicial);
        }
    }

    public ArrayList<Tupla> getTuplas() {
        if (tuplas.isEmpty()) {
            System.err.println("Advertencia: No se han generado tuplas");
        }
        return new ArrayList<>(tuplas);
    }
}