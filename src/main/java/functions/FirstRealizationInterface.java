package functions;

public class FirstRealizationInterface implements FunctionOneFloatArgument {
    private double a;
    private double b;
    private double A;
    private double B;

    public FirstRealizationInterface(double a, double b, double A, double B){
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
            throw new IllegalArgumentException("выход за границу");
        }
        return A*x+B;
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