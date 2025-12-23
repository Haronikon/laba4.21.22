package functional;

import functions.*;

public class IntegralFunction<T extends FunctionOneFloatArgument> implements Functional<T> {
    private double a;
    private double b;
    private int n;

    public IntegralFunction(double a, double b, int n) {
        this.a = a;
        this.b = b;
        this.n = n;
    }

    @Override
    public double calculate(T function) {
        if (a < function.getA() || b > function.getB()) {
            throw new IllegalArgumentException("");
        }
        double sum = 0;
        double h = (b - a) / n;
        for (int i = 0; i < n; i++) {
            double x_i = a + i * h;
            double x = x_i + h / 2;
            sum += function.calculateX(x);
        }
        return h * sum;
    }

}