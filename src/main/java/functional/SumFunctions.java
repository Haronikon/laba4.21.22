package functional;
import functions.*;

public class SumFunctions<T extends FunctionOneFloatArgument> implements Functional<T>{
    @Override
    public double calculate(T function){
        double a = function.getA();
        double b = function.getB();
        double c = (function.getB()- function.getA())/2;

        return function.calculateX(a)+function.calculateX(b)+function.calculateX(c);
    }

}