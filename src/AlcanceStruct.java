public class AlcanceStruct {
    public static void main(String[] args) {
        Scope currentScope;

        currentScope = new GlobalScope();
        currentScope.define(new BuiltInTypeSimbol("int"));
        currentScope.define(new BuiltInTypeSimbol("float"));
        currentScope.define(new BuiltInTypeSimbol("void"));

        // struct A
        StructSymbol ss = new StructSymbol("A", currentScope);
        currentScope.define(ss);
        currentScope = ss;

        // int x
        BuiltInTypeSimbol t = (BuiltInTypeSimbol) currentScope.resolve("int");
        if (t == null) {} // Exception
        currentScope.define(new VariableSymbol("x", "int"));

        // float y
        t = (BuiltInTypeSimbol) currentScope.resolve("float");
        if (t == null) {} // Exception
        currentScope.define(new VariableSymbol("y", "int"));

        currentScope = currentScope.getEnclosingScope(); // Sale del struct

        // void f()
        BuiltInTypeSimbol rt = (BuiltInTypeSimbol) currentScope.resolve("void");
        if (rt == null) {} // Exception

        VariableSymbol[] argumentos = {}; // Array vacío de argumentos
        MethodSymbol m = new MethodSymbol("f", argumentos, currentScope); // Usar constructor con argumentos
        currentScope.define(m);
        currentScope = m;

        currentScope = new LocalScope(currentScope);

        // A a
        ss = (StructSymbol) currentScope.resolve("A");
        if (ss == null) {} // Exception

        currentScope.define(new VariableSymbol("a", "Null")); // Usar ss como tipo

        // a.x = 1
        VariableSymbol aVar = (VariableSymbol) currentScope.resolve("a");
        // Resolver el miembro x de la estructura A
        VariableSymbol xField = (VariableSymbol) ss.resolveMember("x");

        if (xField == null) {} // Exception

        // Imprimir información para debugging (como en el código de prueba)
        System.out.println("Struct A: " + ss.toString());
        System.out.println("Variable a: " + aVar.toString());
        System.out.println("Field x: " + (xField != null ? xField.toString() : "null"));

        currentScope = currentScope.getEnclosingScope(); // Sale del bloque
        currentScope = currentScope.getEnclosingScope(); // Sale de f
    }
}