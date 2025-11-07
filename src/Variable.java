public class Variable extends Symbol {
    private float valor = 0;

    public Variable(String nombre, Type tipo) {
        super(nombre, String.valueOf(tipo));
    }

    public void setValor(float valor) {
        this.valor = valor;
    }

    public float getValor() {
        return valor;
    }
}