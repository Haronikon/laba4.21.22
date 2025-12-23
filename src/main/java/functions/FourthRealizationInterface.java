package functions;

import static java.lang.Math.exp;

public class FourthRealizationInterface implements FunctionOneFloatArgument {
    private double A;
    private double B;
    private double a;
    private double b;

    public FourthRealizationInterface(double a, double b, double A, double B){
        if(a>b){
            throw new IllegalArgumentException("");
        }
        this.a = a;
        this.b = b;
        this.A = A;
        this.B = B;
    }
    @Override
    public double calculateX(double x){
        if(x<a || x>b){
            throw new IllegalArgumentException();
        }
        return A*exp(x)+B;

    }
    @Override
    public double getA(){
        return a;
    }
    @Override
    public double getB(){
        return b;
    }

}
