public class Calculator {

    @Command("somar")
    private int add(int a, int b) {
        return a + b;
    }

    @Command("potencia")
    public double power(double a, double b) {
        return Math.pow(a, b);
    }

    @Command("concatenar")
    public String concat(String a, String b) {
        return a + b;
    }

    public void reset() {
        // ...
    }
}