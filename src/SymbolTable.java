import java.util.*;

public class SymbolTable implements Scope {
    private Map<String, Symbol> symbols = new HashMap<>();
    private String scopeName = "global";

    public SymbolTable() {
        initTypeSystem();
    }

    protected void initTypeSystem() {
        // Tipos predefinidos del pseudocódigo
        define(new Symbol("entero", "tipo"));
        define(new Symbol("real", "tipo"));
        define(new Symbol("cadena", "tipo"));
        define(new Symbol("booleano", "tipo"));
    }

    @Override
    public String getScopeName() { return scopeName; }

    @Override
    public Scope getEnclosingScope() { return null; }

    @Override
    public void define(Symbol sym) {
        symbols.put(sym.getName(), sym);
    }

    @Override
    public Symbol resolve(String name) {
        return symbols.get(name);
    }

    @Override
    public List<Symbol> getAllSymbols() {
        return new ArrayList<>(symbols.values());
    }

    public boolean isDeclared(String name) {
        return symbols.containsKey(name);
    }

    @Override
    public String toString() {
        return getScopeName() + ":" + symbols;
    }


}