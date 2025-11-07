import java.util.List;

public class LocalScope extends BaseScope {
    public LocalScope(Scope currentScope) {
        super(currentScope);
    }

    public String getScopeName() {
        return "local";
    }

    @Override
    public List<Symbol> getAllSymbols() {
        return List.of();
    }
}