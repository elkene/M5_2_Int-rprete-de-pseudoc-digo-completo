public interface Alcance {
    public String getAlcanceNombre();
    public Alcance getCerrandoAlcance();
    public void define(Symbol simbolo);
    public Symbol resolver(String nombre);
}
