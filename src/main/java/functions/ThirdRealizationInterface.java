package functions;

public class ThirdRealizationInterface implements FunctionOneFloatArgument {
    private double A;
    private double B;
    private double C;
    private double D;
    private double a;
    private double b;

    public ThirdRealizationInterface(double a, double b, double A, double B,double C, double D){
        if(a>b){
            throw new IllegalArgumentException("");
        }
        this.a = a;
        this.b = b;
        this.A = A;
        this.B = B;
        this.C = C;
        this.D = D;
    }
    @Override
    public double calculateX(double x){
        if(x<a || x>b){
            throw new IllegalArgumentException();
        }
        return (A*x + B) / (C*x + D);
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
