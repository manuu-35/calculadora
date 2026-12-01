public class calculadora {
    public static int sumar(int a, int b) {
        return a + b;
    }
    public static int restar(int a, int b) {
        return a - b;
    }
    public static double multiplicar(int a, int b) {
        return (double) a * b;
    }
    public static double dividir(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("No se puede dividir entre cero");
        }
        return (double) a / b;
    }
    public static int potencia(int base, int exponente) {
        return (int) Math.pow(base, exponente);
    }
    public static int maximo(int a, int b) {
        return Math.max(a, b);
    }





}