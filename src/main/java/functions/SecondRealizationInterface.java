package functions;

import static java.lang.Math.sin;
import static java.lang.Math.toRadians;

public class SecondRealizationInterface implements FunctionOneFloatArgument {
    private double A;
    private double B;
    private double a;
    private double b;

    public SecondRealizationInterface(double a, double b, double A, double B){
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

        return A*sin(B*x);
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