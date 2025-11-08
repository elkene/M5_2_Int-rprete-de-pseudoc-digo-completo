import java.io.FileReader;
import java.io.IOException;

public class PruebaInterprete {
    public static void main(String[] args) throws LexicalException, SyntaxException, InterruptedException {
        String entrada = LeerPrograma("pseudo_codigo");
        PseudoLexer lexer = new PseudoLexer();
        lexer.analizar(entrada);

        System.out.println("*** Análisis léxico ***\n");
        for (Token t: lexer.getTokens())
            System.out.println(t);

        System.out.println("\n*** Análisis sintáctico ***\n");

        SymbolTable ts = new SymbolTable();

        // PRIMERO: Análisis sintáctico
        PseudoParser parser = new PseudoParser();
        parser.analizar(lexer);

        System.out.println("\n*** Tabla de símbolos ***\n");
        for (Symbol s: ts.getAllSymbols())
            System.out.println(s);

        // SEGUNDO: Generación de tuplas
        System.out.println("\n*** Generando tuplas ***\nCargando...");
        int milisegundos = 3000;
        Thread.sleep(milisegundos);
        PseudoGenerator generador = new PseudoGenerator(lexer.getTokens());
        generador.generarTuplas();

        System.out.println("\n*** Tuplas generadas ***\n");
        for (Tupla t: generador.getTuplas()) {
            System.out.println(t);
        }


        System.out.println("\n*** Ejecución del programa ***\n");

        PseudoInterprete interprete = new PseudoInterprete(ts);
        interprete.interpretar(generador.getTuplas());
    }

    private static String LeerPrograma(String nombre){
        StringBuilder entrada= new StringBuilder();

        try {
            FileReader reader=new FileReader(nombre);
            int caracter;

            while((caracter=reader.read()) != -1)
                entrada.append((char) caracter);

            reader.close();
            return entrada.toString();

        } catch (IOException e) {
            return "";
        }
    }
}