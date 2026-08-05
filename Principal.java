public class Principal {

    public static void main(String[] args) {

        Calculadora calculadora =  new Calculadora(10, 4);

        System.out.println("Soma: " + calculadora.somar());
        System.out.println("Subtração: " + calculadora.subtrair());
        System.out.println("Multiplicação: " + calculadora.multiplicar());
    }
}
