package functional;


import functions.*;

public interface Functional <T extends FunctionOneFloatArgument>{
    double calculate(T function);
}