import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class MethodSymbol extends Symbol implements Scope  {
    Scope enclosingScope;
    Map<String, Symbol> members = new LinkedHashMap<String, Symbol>();

    public MethodSymbol(String name, VariableSymbol[] orderedArgs, Scope enclosingScope) {
        super(name);
        this.enclosingScope = enclosingScope;
        if (orderedArgs != null) {
            for (VariableSymbol v : orderedArgs) {
                define(v);
            }
        }
    }


    public String getScopeName() {
        return getName();
    }

    public Scope getEnclosingScope() {
        return enclosingScope;
    }

    public void define(Symbol sym) {
        members.put(sym.getName(), sym);
    }

    public Symbol resolve(String name) {
        Symbol s = members.get(name);

        if (s != null)
            return s;

        if (enclosingScope != null)
            return enclosingScope.resolve(name);

        return null;
    }

    @Override
    public List<Symbol> getAllSymbols() {
        return List.of();
    }
}