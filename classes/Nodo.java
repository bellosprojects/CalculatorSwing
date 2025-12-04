package classes;

public class Nodo {

    /*
    Clase que representa un nodo en el arbol de expresion.
    Cada nodo tiene un tipo, un valor y referencias a nodos hijos izquierdo y derecho.
    Proporciona metodos para verificar la validez del nodo y calcular su valor numerico

    Además, incluye un metodo estatico para calcular el factorial de un numero entero.

    Atributos:
    - tipo: El tipo de nodo (numero, operador binario, operador unario, funcion, constante, error).
    - valor: El valor asociado al nodo (numero, simbolo de operador, nombre de funcion, etc.).
    - left: Referencia al nodo hijo izquierdo (si aplica).
    - right: Referencia al nodo hijo derecho (si aplica).

    Metodos:
    - toString(): Devuelve una representacion en cadena del nodo y sus hijos.
    - verify(): Verifica la validez del nodo y sus hijos, marcando errores si
        se encuentran.
    - getValue(): Calcula y devuelve el valor numerico del nodo basado en su tipo y valor.
    - factorial(int n): Metodo estatico que calcula el factorial de un numero entero n.
    */

    public String tipo, valor;
    public Nodo left = null, right = null;

    public Nodo(String tipo, String valor, Nodo left, Nodo right){

        this.tipo = tipo;
        this.valor = valor;
        this.left = left;
        this.right = right;

    }

    @Override
    public String toString(){
        if (left == null && right == null) return String.format("(%s, %s)", tipo, valor);
        return String.format("(%s, %s){", tipo, valor) + left.toString() + right.toString() + "}";
    }

    public Nodo verify(){

        /*
        Verifica la validez del nodo y sus hijos, marcando errores si se encuentran.
        Devuelve el nodo verificado.

        Si el nodo es de tipo "by" (operador binario), verifica ambos hijos.
        Si el nodo es de tipo "un" (operador unario) o "func" (funcion), verifica el hijo izquierdo.
        Si se encuentra un error en algun hijo, el nodo actual se marca como "error" y se asigna el mensaje de error correspondiente.
        De lo contrario, devuelve el nodo sin cambios.
        */

        if (this.tipo.equals("by")){
            Nodo leftVerified = this.left.verify();
            Nodo rightVerified = this.right.verify();
            if (leftVerified.tipo.equals("error")){
                this.tipo = "error";
                this.valor = leftVerified.valor;
                return this;
            }
            if (rightVerified.tipo.equals("error")){
                this.tipo = "error";
                this.valor = rightVerified.valor;
                return this;
            }
        } else if (this.tipo.equals("un") || this.tipo.equals("func")){
            Nodo leftVerified = this.left.verify();
            if (leftVerified.tipo.equals("error")){
                this.tipo = "error";
                this.valor = leftVerified.valor;
                return this;
            }
        }
        return this;
    }

    public double getValue(){

        /*
        Calcula y devuelve el valor numerico del nodo basado en su tipo y valor.
        Si el nodo es de tipo "error", devuelve NaN (aunque esto se maneja con verify).
        Si el nodo es de tipo "numero", convierte y devuelve su valor como double.
        Si el nodo es de tipo "by" (operador binario), calcula el valor de ambos hijos y aplica la operacion correspondiente.
        Si el nodo es de tipo "un" (operador unario), calcula el valor del hijo izquierdo y aplica la operacion correspondiente.
        Si el nodo es de tipo "func" (funcion), calcula el valor del hijo izquierdo y aplica la funcion matematica correspondiente.
        Si el nodo es de tipo "const" (constante), devuelve el valor numerico de la constante (pi o e).
        Si el tipo no es reconocido, devuelve NaN.

        */

        if (this.tipo.equals("error")) return Double.NaN;

        if (this.tipo.equals("numero")) return (double) Double.parseDouble(this.valor);

        else if (this.tipo.equals("by")){
            double valueLeft = this.left.getValue();
            double valueRight = this.right.getValue();

            double result = 0;

            switch (valor) {
                case "+":
                    result = valueLeft + valueRight;
                    break;
                case "-":
                    result = valueLeft - valueRight;
                    break;
                case "/":
                    result = valueLeft / valueRight;
                    break;
                case "×":
                    result = valueLeft * valueRight;
                    break;
                case "%":
                    result = valueLeft % valueRight;
                    break;
                case "^":
                    result = Math.pow(valueLeft, valueRight);
                    break;
            
                default:
                    result = 0;
                    break;
            }

            return result;

        } 
        else if (this.tipo.equals("un")){
            double value = this.left.getValue();
            double result = 0;

            switch (valor) {
                case "+":
                    result = value;
                    break;
                case "-":
                    result = -value;
                    break;
                case "!":
                    result = factorial((int) value);
                    break;
                case "√":
                    result = Math.sqrt(value);
                    break;
            
                default:
                    result = value;
                    break;
            }

            return result;
        }
        else if (this.tipo.equals("func")){
            double value = this.left.getValue();
            double result = 0;

            switch (valor.toLowerCase()) {
                case "sin":
                    result = Math.sin(value);
                    break;
                case "cos":
                    result = Math.cos(value);
                    break;
                case "tan":
                    result = Math.tan(value);
                    break;
                case "log":
                    result = Math.log10(value);
                    break;
                case "ln":
                    result = Math.log(value);
                    break;
            
                default:
                    result = value;
                    break;
            }

            return result;
        }
        else if (this.tipo.equals("const")){
            switch (this.valor) {
                case "pi":
                    return Math.PI;
                case "e":
                    return Math.E;
                default:
                    return Double.NaN;
            }
        }

        return Double.NaN;
    }

    private static int factorial(int n){

        /*
        Calcula el factorial de un numero entero n de forma recursiva.
        Si n es 0 o 1, devuelve 1.
        Si n es mayor que 1, devuelve n multiplicado por el factorial de (n-1).
        */

        if (n <= 1) return 1;
        return n*factorial(n-1);
    }
}