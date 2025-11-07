public class Asignacion extends Tupla {
    Token variable, valor1, valor2, operador;

    public Asignacion(Token variable, Token valor, int sv, int sf) {
        super(sv, sf);
        this.variable = variable;
        this.valor1 = valor;
    }

    public Asignacion(Token variable, Token valor1, Token operador, Token valor2, int sv, int sf) {
        super(sv, sf);
        this.variable = variable;
        this.valor1 = valor1;
        this.valor2 = valor2;
        this.operador = operador;
    }

    public String toString() {
        if (operador == null)
            return "( " + super.toString() + ", [ \"" + variable + ", " + valor1 + "\" ] )";
        else
            return "( " + super.toString() + ", [ " + variable + ", " + valor1 + ", " + operador + ", " + valor2 + " ] ) ";
    }

    public int ejecutar(SymbolTable ts) {
        // CORRECCIÓN: Mejor manejo de errores
        Variable v = (Variable) ts.resolve(variable.getNombre());

        if (v == null) {
            System.out.println("Error: Variable '" + variable.getNombre() + "' no encontrada en tabla de símbolos");
            System.out.println("Variables en tabla: " + ts.getAllSymbols());
            return saltoVerdadero; // O manejar el error de otra forma
        }

        float operando1 = 0, operando2 = 0;

        if (valor1.getTipo().getNombre().equals(TipoToken.NUMERO))
            operando1 = Float.parseFloat(valor1.getNombre());
        else {
            Variable var1 = (Variable) ts.resolve(valor1.getNombre());
            if (var1 != null) {
                operando1 = var1.getValor();
            } else {
                System.out.println("Error: Variable '" + valor1.getNombre() + "' no encontrada");
                return saltoVerdadero;
            }
        }

        if (valor2 != null) {
            if (valor2.getTipo().getNombre().equals(TipoToken.NUMERO))
                operando2 = Float.parseFloat(valor2.getNombre());
            else {
                Variable var2 = (Variable) ts.resolve(valor2.getNombre());
                if (var2 != null) {
                    operando2 = var2.getValor();
                } else {
                    System.out.println("Error: Variable '" + valor2.getNombre() + "' no encontrada");
                    return saltoVerdadero;
                }
            }
        }

        if (operador == null)
            v.setValor(operando1);
        else {
            switch (operador.getNombre()) {
                case "+":
                    v.setValor(operando1 + operando2);
                    break;
                case "-":
                    v.setValor(operando1 - operando2);
                    break;
                case "*":
                    v.setValor(operando1 * operando2);
                    break;
                case "/":
                    if (operando2 != 0)
                        v.setValor(operando1 / operando2);
                    else {
                        System.out.println("Error: Division entre cero");
                        System.exit(1);
                    }
                    break;
            }
        }
        return saltoVerdadero;
    }
}