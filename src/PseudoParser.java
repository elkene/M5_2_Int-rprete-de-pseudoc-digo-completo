import java.util.ArrayList;

public class PseudoParser {
    private ArrayList<Token> tokens;
    private int indiceToken = 0;
    private SyntaxException ex;
    private SymbolTable tabla = new SymbolTable();

    public void analizar(PseudoLexer lexer) throws SyntaxException {
        tokens = lexer.getTokens();
        ex = null;

        if (Programa()) {
            if (indiceToken == tokens.size()) {
                System.out.println("\nLa sintaxis del programa es correcta");
                System.out.println("\n*** Tabla de símbolos ***");
                for (Symbol s : tabla.getAllSymbols()) {
                    System.out.println("  " + s);
                }
                return;
            }
        }
        throw ex;
    }
    private boolean Programa() {
        if (match(TipoToken.INICIOPROGRAMA))
            if (Enunciados())
                if (match(TipoToken.FINPROGRAMA))
                    return true;
        return false;
    }

    private boolean Enunciados() {
        int indiceAux = indiceToken;
        if (Enunciado()) {
            while (Enunciado());
            return true;
        }
        indiceToken = indiceAux;
        return false;
    }

    private boolean Enunciado() {
        int indiceAux = indiceToken;

        if (currentToken(TipoToken.DECLARACION))
            if (Declaracion())
                return true;

        indiceToken = indiceAux;

        if (currentToken(TipoToken.VARIABLE))
            if (Asignacion())
                return true;

        indiceToken = indiceAux;

        if (currentToken(TipoToken.LEER))
            if (Leer())
                return true;

        indiceToken = indiceAux;

        if (currentToken(TipoToken.ESCRIBIR))
            if (Escribir())
                return true;

        indiceToken = indiceAux;

        if (currentToken(TipoToken.SI))
            if (Si())
                return true;

        indiceToken = indiceAux;

        if (currentToken(TipoToken.MIENTRAS))
            if (Mientras())
                return true;

        indiceToken = indiceAux;

        if (currentToken(TipoToken.REPITE))
            if (Repite())
                return true;

        indiceToken = indiceAux;
        return false;
    }

    private boolean Declaracion() {
        int indiceAux = indiceToken;
        if (match(TipoToken.DECLARACION))
            if (match(TipoToken.DOSPUNTOS))
                if (Variables())
                    return true;
        indiceToken = indiceAux;
        return false;
    }

    private boolean Variables() {
        int indiceAux = indiceToken;

        if (match(TipoToken.VARIABLE)) {
            String nombre = tokens.get(indiceToken - 1).getNombre();

            if (tabla.isDeclared(nombre)) {
                System.out.println("Error semántico: variable '" + nombre + "' ya fue declarada.");
            } else {
                tabla.define(new VariableSymbol(nombre, "entero"));
            }

            if (currentToken(TipoToken.COMA)) {
                if (match(TipoToken.COMA)) {
                    if (Variables()) {
                        return true;
                    }
                }
            }
            return true;
        }

        indiceToken = indiceAux;
        return false;
    }

    private boolean Asignacion() {
        int indiceAux = indiceToken;

        if (match(TipoToken.VARIABLE)) {
            String nombre = tokens.get(indiceToken - 1).getNombre();

            if (!tabla.isDeclared(nombre)) {
                System.out.println("Error semántico: variable '" + nombre + "' no ha sido declarada.");
            }

            if (match(TipoToken.IGUAL))
                if (Expresion())
                    return true;
        }
        indiceToken = indiceAux;
        return false;
    }

    private boolean Expresion() {
        int indiceAux = indiceToken;

        // Primero intentar expresión con operador
        if (Valor()) {
            if (currentToken(TipoToken.OPARITMETICO)) {
                if (match(TipoToken.OPARITMETICO)) {
                    if (Valor()) {
                        return true;
                    }
                }
                indiceToken = indiceAux;
                return false;
            }
            // Si no hay operador, es una expresión simple
            return true;
        }

        indiceToken = indiceAux;
        return false;
    }

    private boolean Valor() {
        int indiceAux = indiceToken;

        // Primero verificar variable (más común)
        if (match(TipoToken.VARIABLE)) {
            String nombre = tokens.get(indiceToken - 1).getNombre();
            if (!tabla.isDeclared(nombre)) {
                System.out.println("Error semántico: variable '" + nombre + "' no ha sido declarada.");
            }
            return true;
        }

        // Luego verificar número
        if (match(TipoToken.NUMERO)) {
            return true;
        }

        // Finalmente verificar expresión entre paréntesis
        if (match(TipoToken.PARENTESISIZQ)) {
            if (Expresion()) {
                if (match(TipoToken.PARENTESISDER)) {
                    return true;
                }
            }
            indiceToken = indiceAux;
            return false;
        }

        indiceToken = indiceAux;
        return false;
    }

    private boolean Leer() {
        int indiceAux = indiceToken;

        if (match(TipoToken.LEER))
            if (match(TipoToken.VARIABLE))
                return true;

        indiceToken = indiceAux;
        return false;
    }

    private boolean Escribir() {
        int indiceAux = indiceToken;

        if (match(TipoToken.ESCRIBIR))
            if (match(TipoToken.CADENA))
                if (match(TipoToken.COMA))
                    if (match(TipoToken.VARIABLE))
                        return true;

        indiceToken = indiceAux;

        if (match(TipoToken.ESCRIBIR))
            if (match(TipoToken.CADENA))
                return true;

        indiceToken = indiceAux;

        if (match(TipoToken.ESCRIBIR))
            if (match(TipoToken.VARIABLE))
                return true;

        indiceToken = indiceAux;
        return false;
    }

    private boolean Si() {
        int indiceAux = indiceToken;

        // Estructura SI-ENTONCES-SINO-FINSI
        if (match(TipoToken.SI))
            if (Comparacion())
                if (match(TipoToken.ENTONCES))
                    if (Enunciados()) {
                        // Verificar si hay SINO (opcional)
                        if (currentToken(TipoToken.SINO)) {
                            if (match(TipoToken.SINO))
                                if (Enunciados())
                                    if (match(TipoToken.FINSI))
                                        return true;
                        } else {
                            // No hay SINO, solo FINSI
                            if (match(TipoToken.FINSI))
                                return true;
                        }
                    }

        indiceToken = indiceAux;
        return false;
    }

    private boolean Mientras() {
        int indiceAux = indiceToken;

        if (match(TipoToken.MIENTRAS))
            if (Comparacion())
                if (Enunciados())
                    if (match(TipoToken.FINMIENTRAS))
                        return true;

        indiceToken = indiceAux;
        return false;
    }

    private boolean Repite() {
        int indiceAux = indiceToken;

        if (match(TipoToken.REPITE))
            if (match(TipoToken.PARENTESISIZQ))
                if (Expresion())
                    if (match(TipoToken.COMA))
                        if (Expresion())
                            if (match(TipoToken.COMA))
                                if (Expresion())
                                    if (match(TipoToken.PARENTESISDER))
                                        if (Enunciados())
                                            if (match(TipoToken.FINREPITE))
                                                return true;

        indiceToken = indiceAux;
        return false;
    }

    private boolean Comparacion() {
        int indiceAux = indiceToken;

        if (match(TipoToken.PARENTESISIZQ))
            if (Expresion())
                if (match(TipoToken.OPRELACIONAL))
                    if (Expresion())
                        if (match(TipoToken.PARENTESISDER))
                            return true;

        indiceToken = indiceAux;
        return false;
    }

    private boolean match(String nombre) {
        if (indiceToken >= tokens.size()) {
            if (ex == null)
                ex = new SyntaxException(nombre, "EOF");
            return false;
        }

        if (currentToken(nombre)) {
            System.out.println("MATCH: " + nombre + ": " + tokens.get(indiceToken).getNombre());
            indiceToken++;
            return true;
        }

        if (ex == null)
            ex = new SyntaxException(nombre, tokens.get(indiceToken).getTipo().getNombre());
        return false;
    }

    private boolean currentToken(String name) {
        if (indiceToken >= tokens.size()) return false;
        return tokens.get(indiceToken).getTipo().getNombre().equals(name);
    }
    public SymbolTable getSymbolTable() {
        return tabla;
    }
}