package classes;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class tokentizador {

    /*
    Clase para tokenizar una expresion matematica en una lista de tokens.
    Proporciona un metodo estatico Tokentizar() que toma una cadena de texto
    y devuelve una lista de tokens reconocidos en la expresion.
    */

    public static class Token {

        /*
            Clase interna que representa un token con un nombre y un valor.
        */
        
        public String name, valor;

        public Token(String name, String valor){
            this.name = name;
            this.valor = valor;
        }

        @Override
        public String toString(){
            return String.format("(%s, %s)", this.name, this.valor);
        }
        
    }

    public static List<Token> Tokentizar(String text){

        /*
        Tokeniza la expresion matematica dada en una lista de tokens.
        Utiliza expresiones regulares para identificar numeros, operadores, parentesis y funciones.
        */

        text = text.replaceAll("\\s+", "");

        List<Token> tokens = new ArrayList<>();

        String ragex = "(\\d+\\.?\\d*)|([!+\\-×√/^%])|([\\(\\)])|([a-z]+)";
        Pattern patron = Pattern.compile(ragex);
        Matcher matcher = patron.matcher(text);


        while (matcher.find()) {
            String valor = matcher.group(0);
            String tipo;

            if(matcher.group(1) != null){
                tipo = "numero";
            } else if (matcher.group(2) != null){
                tipo = "op";
            } else if (matcher.group(3) != null){
                tipo = "par";
            } else if (matcher.group(4) != null){
                tipo = "func";
            } else {
                continue;
            }

            tokens.add(new Token(tipo, valor));
        }

        return tokens;

    }

}