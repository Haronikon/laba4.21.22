package FunctionalTest;

import functional.*;
import functions.*;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class SumFunctionsTest {
    @Test
    public void calculateTest1(){
        FunctionOneFloatArgument f = new FirstRealizationInterface(0,4,1,2);
        Functional<FunctionOneFloatArgument> sum = new SumFunctions<>();
        double res = sum.calculate(f);//2+4+6
        assertEquals(12,res,0.01);
    }
    @Test
    public void calculateTest2(){
        FunctionOneFloatArgument f = new SecondRealizationInterface(0,Math.PI,1,1);
        Functional<FunctionOneFloatArgument> sum = new SumFunctions<>();
        double res = sum.calculate(f);
        assertEquals(1,res,0.01);
    }
    @Test
    public void calculateTest3(){
        FunctionOneFloatArgument f = new ThirdRealizationInterface(0,4,2,4,1,2);
        Functional<FunctionOneFloatArgument> sum = new SumFunctions<>();
        double res = sum.calculate(f);//2+2+2
        assertEquals(6,res,0.01);
    }
    @Test
    public void calculateTest4(){
        FunctionOneFloatArgument f = new FourthRealizationInterface(0,2,2,1);
        Functional<FunctionOneFloatArgument> sum = new SumFunctions<>();
        double res = sum.calculate(f);//3+6,43656+15,7780923168
        assertEquals(25.2146523168,res,0.01);
    }
}