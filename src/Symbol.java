public class Symbol {
    private String name;
    private String type;
    private int lineNumber;

    public Symbol(String name) {
        this.name = name;
    }

    public Symbol(String name, String type) {
        this(name);
        this.type = type;
    }

    public Symbol(String name, String type, int lineNumber) {
        this(name, type);
        this.lineNumber = lineNumber;
    }

    public String getName() { return name; }
    public String getType() { return type; }
    public int getLineNumber() { return lineNumber; }

    public void setType(String type) { this.type = type; }

    @Override
    public String toString() {
        if (type != null) return "<" + name + ":" + type + ">";
        return name;
    }
}