import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class StructSymbol extends ScopedSymbol implements Type, Scope {
    Map<String, Symbol> fields = new Map<String, Symbol>() {
        @Override
        public int size() {
            return 0;
        }

        @Override
        public boolean isEmpty() {
            return false;
        }

        @Override
        public boolean containsKey(Object o) {
            return false;
        }

        @Override
        public boolean containsValue(Object o) {
            return false;
        }

        @Override
        public Symbol get(Object o) {
            return null;
        }

        @Override
        public Symbol put(String s, Symbol symbol) {
            return null;
        }

        @Override
        public Symbol remove(Object o) {
            return null;
        }

        @Override
        public void putAll(Map<? extends String, ? extends Symbol> map) {

        }

        @Override
        public void clear() {

        }

        @Override
        public Set<String> keySet() {
            return Set.of();
        }

        @Override
        public Collection<Symbol> values() {
            return List.of();
        }

        @Override
        public Set<Entry<String, Symbol>> entrySet() {
            return Set.of();
        }
    };

    public StructSymbol(String name, Scope parent) {
        super(name, parent);
    }

    public Symbol resolveMember(String name) {
        return fields.get(name);
    }

    public Map<String, Symbol> getMembers() {
        return fields;
    }

    public String toString() {
        return "struct " + getName() + ":{" + fields.keySet().toString() + "}";
    }

    @Override
    public void define(Symbol sym) {

    }

    @Override
    public List<Symbol> getAllSymbols() {
        return List.of();
    }
}