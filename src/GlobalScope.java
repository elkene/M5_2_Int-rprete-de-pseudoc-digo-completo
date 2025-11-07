import java.util.List;

public class GlobalScope extends BaseScope {
    public GlobalScope() {
        super(null);
    }

    public String getScopeName() {
        return "global";
    }

    @Override
    public List<Symbol> getAllSymbols() {
        return List.of();
    }
}