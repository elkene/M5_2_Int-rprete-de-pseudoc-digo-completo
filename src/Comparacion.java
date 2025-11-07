public class Comparacion extends Tupla {
    Token valor1, valor2, operador;

    public Comparacion(Token valor1, Token operador, Token valor2, int sv, int sf) {
        super(sv, sf);
        this.valor1 = valor1;
        this.valor2 = valor2;
        this.operador = operador;
    }

    public String toString() {
        return "{ " + super.toString() + ", [ " + valor1 + ", " + operador + ", " + valor2 + " ] } ";
    }

    public int ejecutar(SymbolTable ts) {
        float operando1 = 0, operando2 = 0;

        // Obtener primer operando
        if (valor1.getTipo().getNombre().equals("NUMERO")) {
            operando1 = Float.parseFloat(valor1.getNombre());
        } else {
            Symbol symbol1 = ts.resolve(valor1.getNombre());
            if (symbol1 == null) {
                System.out.println("Error: Variable '" + valor1.getNombre() + "' no encontrada en tabla de símbolos");
                return saltoFalso; // O manejar el error como prefieras
            }
            // Verificar el tipo correcto del símbolo
            if (symbol1 instanceof Variable) {
                operando1 = ((Variable) symbol1).getValor();
            } else if (symbol1 instanceof VariableSymbol) {
                // Si es VariableSymbol, necesitas obtener el valor de otra manera
                // Depende de cómo esté implementada tu jerarquía de clases
                operando1 = 0; // Valor por defecto o lanzar error
                System.out.println("Error: VariableSymbol no soportado en comparación");
            }
        }

        // Obtener segundo operando
        if (valor2.getTipo().getNombre().equals("NUMERO")) {
            operando2 = Float.parseFloat(valor2.getNombre());
        } else {
            Symbol symbol2 = ts.resolve(valor2.getNombre());
            if (symbol2 == null) {
                System.out.println("Error: Variable '" + valor2.getNombre() + "' no encontrada en tabla de símbolos");
                return saltoFalso;
            }
            if (symbol2 instanceof Variable) {
                operando2 = ((Variable) symbol2).getValor();
            } else if (symbol2 instanceof VariableSymbol) {
                operando2 = 0;
                System.out.println("Error: VariableSymbol no soportado en comparación");
            }
        }

        // Realizar comparación
        switch (operador.getNombre()) {
            case "<": return operando1 < operando2 ? saltoVerdadero : saltoFalso;
            case "<=": return operando1 <= operando2 ? saltoVerdadero : saltoFalso;
            case ">": return operando1 > operando2 ? saltoVerdadero : saltoFalso;
            case ">=": return operando1 >= operando2 ? saltoVerdadero : saltoFalso;
            case "==": return operando1 == operando2 ? saltoVerdadero : saltoFalso;
            case "!=": return operando1 != operando2 ? saltoVerdadero : saltoFalso;
            default:
                System.out.println("Error: Operador desconocido '" + operador.getNombre() + "'");
                return saltoFalso;
        }
    }
}