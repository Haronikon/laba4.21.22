package FunctionTest;

import functions.FirstRealizationInterface;
import functions.ThirdRealizationInterface;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ThirdRealizationInterfaceTest {
    @Test
    public void ThirdRealizationInterfaceTest1(){
        ThirdRealizationInterface third= new
                ThirdRealizationInterface(0,5,6,9,4,5);

    }
    @Test(expected = IllegalArgumentException.class)
    public void ThirdRealizationInterfaceTestWrong(){
        ThirdRealizationInterface third = new
                ThirdRealizationInterface(6,5,1,2,4,5);
    }
    @Test
    public void calculateXTest(){
        ThirdRealizationInterface third = new
                ThirdRealizationInterface(0,5,17,6,5,10);
        double res = third.calculateX(2);
        assertEquals(2,res,0.01);
    }

    @Test(expected = IllegalArgumentException.class)
    public void calculateXTestWrong1(){
        ThirdRealizationInterface third = new
                ThirdRealizationInterface(0,5,6,9,4,5);
        double res = third.calculateX(-1);
    }
    @Test(expected = IllegalArgumentException.class)
    public void calculateXTestWrong2(){
        ThirdRealizationInterface third = new
                ThirdRealizationInterface(0,5,6,9,4,5);
        double res = third.calculateX(6);
    }
    @Test
    public void getATest(){
        ThirdRealizationInterface third = new
                ThirdRealizationInterface(0,5,6,9,4,5);
        double a1 = third.getA();
        assertEquals(0,a1,0.01);
    }
    @Test
    public void getBTest(){
        ThirdRealizationInterface third = new
                ThirdRealizationInterface(0,5,6,9,4,5);
        double b1 = third.getB();
        assertEquals(5,b1,0.01);
    }
}