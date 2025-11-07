import java.io.FileReader;
import java.io.IOException;

public class AlcanceAnidado{
    public static void main(String[] args) throws LexicalException,SyntaxException, SemanticException{
        Scope alcanceActual;

        alcanceActual = new GlobalScope();

        alcanceActual.define(new BuiltInTypeSimbol("int"));
        alcanceActual.define(new BuiltInTypeSimbol("float"));
        alcanceActual.define(new BuiltInTypeSimbol("void"));

        BuiltInTypeSimbol t = (BuiltInTypeSimbol)alcanceActual.resolve("int");
        if(t==null){}
        alcanceActual.define(new VariableSymbol("i","int"));
        System.out.println(t.toString());

        BuiltInTypeSimbol rt = (BuiltInTypeSimbol) alcanceActual.resolve("void");
        if(rt==null){}


        VariableSymbol[] argumentos ={};

        MethodSymbol m = new MethodSymbol("f",argumentos,alcanceActual);
        alcanceActual.define(m);
        System.out.print(m.toString());
        System.out.println(rt.toString());

        t = (BuiltInTypeSimbol) alcanceActual.resolve("int");
        if(rt==null){}
        alcanceActual.define(new VariableSymbol("y","int"));
        System.out.println(t.toString());

        alcanceActual = new LocalScope(alcanceActual);
        t = (BuiltInTypeSimbol) alcanceActual.resolve("int");
        if(rt==null){}
        alcanceActual.define(new VariableSymbol("i","int"));
        System.out.println(t.toString());

        alcanceActual = new LocalScope(alcanceActual);
        t = (BuiltInTypeSimbol) alcanceActual.resolve("int");
        if(rt==null){}
        alcanceActual.define(new VariableSymbol("y","int"));
        System.out.println(t.toString());

        m = new MethodSymbol("f",argumentos,alcanceActual);
        alcanceActual.define(m);
        System.out.print(m.toString());
        System.out.println(rt.toString());

        t = (BuiltInTypeSimbol) alcanceActual.resolve("int");
        if(rt==null){}
        alcanceActual.define(new VariableSymbol("g","int"));
        System.out.println(t.toString());
    }
}


