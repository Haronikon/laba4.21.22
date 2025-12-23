package FunctionTest;

import functions.FirstRealizationInterface;
import functions.SecondRealizationInterface;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class SecondRealizationInterfaceTest {
    @Test
    public void SecondRealizationInterfaceTest1(){
        SecondRealizationInterface second = new
                SecondRealizationInterface(0,5,1,2);

    }
    @Test(expected = IllegalArgumentException.class)
    public void SecondRealizationInterfaceTestWrong(){
        SecondRealizationInterface second = new
                SecondRealizationInterface(6,5,1,2);
    }
    @Test
    public void calculateXTest(){
        SecondRealizationInterface second = new
                SecondRealizationInterface(0,Math.PI,2,3);
        double res = second.calculateX(3);
        assertEquals(0.8,res,0.05);
    }
    @Test(expected = IllegalArgumentException.class)
    public void calculateXTestWrong1(){
        SecondRealizationInterface second = new
                SecondRealizationInterface(0,5,1,2);
        double res = second.calculateX(-1);
    }
    @Test(expected = IllegalArgumentException.class)
    public void calculateXTestWrong2(){
        SecondRealizationInterface second = new
                SecondRealizationInterface(0,5,1,2);
        double res = second.calculateX(6);
    }
    @Test
    public void getATest(){
        SecondRealizationInterface second = new
                SecondRealizationInterface(0,5,1,2);
        double a1 = second.getA();
        assertEquals(0,a1,0.01);
    }
    @Test
    public void getBTest(){
        SecondRealizationInterface second = new
                SecondRealizationInterface(0,5,1,2);
        double b1 = second.getB();
        assertEquals(5,b1,0.01);
    }

}