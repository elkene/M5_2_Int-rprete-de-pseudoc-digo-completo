public class Token {
    private TipoToken tipo;
    private String nombre;
    private int linea;

    public Token(TipoToken tipo, String nombre) {
        this.tipo = tipo;
        this.nombre = nombre;
        this.linea = -1;
    }

    public Token(TipoToken tipo, String nombre, int linea) {
        this.tipo = tipo;
        this.nombre = nombre;
        this.linea = linea;
    }

    public TipoToken getTipo() { return tipo; }
    public String getNombre() { return nombre; }
    public int getLinea() { return linea; }

    @Override
    public String toString() {
        return "Token{" + tipo.getNombre() + ", valor='" + nombre + "', línea=" + linea + "}";
    }
}
