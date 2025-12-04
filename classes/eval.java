package classes;

import java.util.List;
import classes.tokentizador.Token;

public class eval {

    /*
    Clase para evaluar expresiones matematicas a partir de una lista de tokens.
    Construye un arbol de expresion y proporciona metodos para analizar y evaluar la expresion.
    */
    
    public List<Token> tokens;
    public Token currentToken;
    public int pos;

    public eval(List<Token> tokens){
        this.tokens = tokens;
        this.currentToken = null;
        this.pos = -1;
        this.advance();
    }

    private void advance(){

        /*
        Avanza al siguiente token en la lista de tokens.
        Actualiza el token actual y la posicion.
        */

        this.pos++;
        if (this.pos < this.tokens.size()){
            this.currentToken = this.tokens.get(this.pos);
        }else {
            this.currentToken = null;
        }
    }

    public Nodo createTree(){

        /*
         Crea el arbol de expresion a partir de la lista de tokens.
         Inicia el proceso de parseo llamando al metodo parseAS().
        */

        return parseAS();
    }

    private Nodo parseAS(){

        /*
            Parsea operaciones de suma y resta.
            Maneja la precedencia de operadores llamando a parseMD() para operandos.
        */

        Nodo left = parseMD();

        while (this.currentToken != null && "+-".contains(this.currentToken.valor)) {
            String op = this.currentToken.valor;
            this.advance();
            Nodo right = parseMD();
            left = new Nodo("by", op, left, right);
        }

        return left;
    }

    private Nodo parseMD(){

        /*
            Parsea operaciones de multiplicacion, division y modulo.
            Maneja la precedencia de operadores llamando a parseUnary() para operandos.
        */

        Nodo left = parseUnary();

        while (this.currentToken != null && "×/%".contains(this.currentToken.valor)) {
            String op = this.currentToken.valor;
            this.advance();
            Nodo right = parseUnary();
            left = new Nodo("by", op, left, right);
        }

        return left;
    }

    private Nodo parseUnary(){

        /*
            Parsea operaciones unarias como negacion y funciones matematicas.
            Llama a parsePOW() para manejar operandos.
        */

        if(this.currentToken != null && "-+!√".contains(this.currentToken.valor)){

            String op = this.currentToken.valor;
            this.advance();

            Nodo value = this.parsePOW();
            return new Nodo("un", op, value, null);

        }
        return parsePOW();
    }

    private Nodo parsePOW(){

        /*
            Parsea operaciones de potencia.
            Llama a parseParentesis() para manejar operandos.
        */

        Nodo left = parseParentesis();

        while (this.currentToken != null && this.currentToken.valor.equals("^")) {
            this.advance();
            Nodo right = parsePOW();
            left = new Nodo("by", "^", left, right);
        }

        return left;
    }

    private Nodo parseParentesis(){

        /*
            Parsea expresiones entre parentesis.
            Llama a parseAS() para manejar el contenido dentro de los parentesis.
        */

        if(this.currentToken != null && this.currentToken.valor.equals("(")){

            this.advance();

            Nodo valor = this.parseAS();

            if (this.currentToken == null || !this.currentToken.valor.equals(")")){
                return new Nodo("error", "Parentesis sin cerrar", null, null);
            }
            this.advance();
            return valor;

        }

        return parseValue();
    }

    private Nodo parseValue(){

        /*
            Parsea valores numericos, constantes y funciones.
            Maneja errores si el token actual no es un valor valido.
        */

        if(this.currentToken == null){
            return new Nodo("error", "Se esperaba un numero", null, null);
        }

        if (this.currentToken.name.equals("numero")){
            String valor = this.currentToken.valor;
            advance();
            return new Nodo("numero", valor, null, null);
        } else if (this.currentToken.valor.equals("pi")){
            advance();
            return new Nodo("const", "pi", null, null);
        } else if (this.currentToken.valor.equals("e")){
            advance();
            return new Nodo("const", "e", null, null);
        } else if (this.currentToken.name.equals("func")){
            String funcName = this.currentToken.valor;
            advance();
            if (this.currentToken == null || !this.currentToken.valor.equals("(")){
                return new Nodo("error", "Se esperaba un numero", null, null);
            }
            this.advance();
            Nodo argumento = parseAS();
            if (this.currentToken == null || !this.currentToken.valor.equals(")")){
                return new Nodo("error", "Parentesis sin cerrar", null, null);
            }
            this.advance();
            return new Nodo("func", funcName, argumento, null);
        }else {
            advance();
            return new Nodo("error", "Se esperaba un numero", null, null);
        }
    }

}
