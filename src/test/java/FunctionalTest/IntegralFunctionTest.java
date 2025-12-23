package FunctionalTest;

import functional.*;
import functions.*;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class IntegralFunctionTest {
    @Test
    public void IntegralFunctionTest1(){
        IntegralFunction integralFunction = new IntegralFunction(0,1,1000);
    }

    @Test(expected = IllegalArgumentException.class)
    public void IntegralFunctionTestNeg(){
        FunctionOneFloatArgument f1 = new FirstRealizationInterface(0,1,2,3);
        Functional<FunctionOneFloatArgument> t1 = new IntegralFunction<>(0,2,2);
        double res = t1.calculate(f1);
        FunctionOneFloatArgument f2 = new FirstRealizationInterface(-1,1,2,3);
        Functional<FunctionOneFloatArgument> t2 = new IntegralFunction<>(0,2,2);
        double res1 = t2.calculate(f2);
    }
    @Test
    public void calculateTest1(){
        FunctionOneFloatArgument f = new FirstRealizationInterface(0,1,2,3);
        Functional<FunctionOneFloatArgument> t = new IntegralFunction<>(0,1,2);
        double res = t.calculate(f);
        assertEquals(4,res,0.01);
    }
    @Test
    public void calculateTest2(){
        FunctionOneFloatArgument f = new SecondRealizationInterface(0,Math.PI,2,1);
        Functional<FunctionOneFloatArgument> t = new IntegralFunction<>(0,1,100);
        double res = t.calculate(f);
        assertEquals(0.91,res,0.01);
    }
    @Test
    public void calculateTest3(){
        FunctionOneFloatArgument f = new ThirdRealizationInterface(0,1,2,4,1,2);
        Functional<FunctionOneFloatArgument> t = new IntegralFunction<>(0,1,100);
        double res = t.calculate(f);
        assertEquals(2,res,0.01);
    }
    @Test
    public void calculateTest4(){
        FunctionOneFloatArgument f = new FourthRealizationInterface(0,1,1,2);
        Functional<FunctionOneFloatArgument> t = new IntegralFunction<>(0,1,100);
        double res = t.calculate(f);
        assertEquals(3.7,res,0.05);
    }
}