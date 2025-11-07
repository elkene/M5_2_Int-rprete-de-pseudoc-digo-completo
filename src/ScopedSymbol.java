import java.util.Map;

public abstract class ScopedSymbol extends Symbol implements Scope {
    Scope enclosingScope;

    public ScopedSymbol(String name, Scope enclosingScope) {
        super(name);
        this.enclosingScope = enclosingScope;
    }


    public Symbol resolve(String name) {
        assert getMembers() != null;
        Symbol s = (Symbol) getMembers().get(name);

        if (s != null)
            return s;

        // if not here, check any enclosing scope
        if (getEnclosingScope() != null) {
            return getEnclosingScope().resolve(name);
        }

        return null; // not found
    }

    public Symbol resolveType(String name) {
        return resolve(name);
    }



    public Scope getEnclosingScope() {
        return enclosingScope;
    }

    public String getScopeName() {
        return getName();
    }

    /**
     * Indicate how subclasses store scope members. Allows us to
     * factor out common code in this class.
     */
    public abstract Map<String, Symbol> getMembers();

}