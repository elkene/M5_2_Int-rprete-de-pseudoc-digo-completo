import java.io.FileReader;
import java.io.IOException;

public class PruebaParser{
    public static void main(String[] args) throws LexicalException,SyntaxException{
        String entrada = leerPrograma("pseudo_codigo");
        PseudoLexer lexer= new PseudoLexer();
        lexer.analizar(entrada);

        System.out.println("*** Analisis lexico ***\n");

        for(Token t: lexer.getTokens()){
            System.out.println(t);
        }

        System.out.println("\n*** Analisis sintactico ***\n");

        PseudoParser parser = new PseudoParser();
        parser.analizar(lexer);
    }

    private static String leerPrograma(String nombre){
        String entrada="";

        try {
            FileReader reader=new FileReader(nombre);
            int caracter;

            while((caracter=reader.read()) != -1)
                entrada+=(char) caracter;
            
            reader.close();
            return entrada;
            
        } catch (IOException e) {
            return "";
        }
    }
}