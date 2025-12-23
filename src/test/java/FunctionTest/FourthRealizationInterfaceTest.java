package FunctionTest;

import functions.FirstRealizationInterface;
import functions.FourthRealizationInterface;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class FourthRealizationInterfaceTest {
    @Test
    public void fourthRealizationInterfaceTest1(){
        FourthRealizationInterface fourth = new
                FourthRealizationInterface(0,5,1,2);

    }
    @Test(expected = IllegalArgumentException.class)
    public void fourthRealizationInterfaceTestWrong(){
        FourthRealizationInterface fourthRealizationInterface = new
                FourthRealizationInterface(6,5,1,2);
    }
    @Test
    public void calculateXTest(){
        FourthRealizationInterface fourth = new
                FourthRealizationInterface(0,5,1,2);
        double res = fourth.calculateX(0);
        assertEquals(3,res,0.01);
    }
    @Test(expected = IllegalArgumentException.class)
    public void calculateXTestWrong1(){
        FourthRealizationInterface fourth = new
                FourthRealizationInterface(0,5,1,2);
        double res = fourth.calculateX(-1);
    }
    @Test(expected = IllegalArgumentException.class)
    public void calculateXTestWrong2(){
        FourthRealizationInterface fourth = new
                FourthRealizationInterface(0,5,1,2);
        double res = fourth.calculateX(6);
    }
    @Test
    public void getATest(){
        FourthRealizationInterface fourth = new
                FourthRealizationInterface(0,5,1,2);
        double a1 = fourth.getA();
        assertEquals(0,a1,0.01);
    }
    @Test
    public void getBTest(){
        FourthRealizationInterface fourth = new
                FourthRealizationInterface(0,5,1,2);
        double b1 = fourth.getB();
        assertEquals(5,b1,0.01);
    }
}