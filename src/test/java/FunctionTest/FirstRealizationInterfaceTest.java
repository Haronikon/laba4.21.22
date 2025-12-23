package FunctionTest;

import functions.FirstRealizationInterface;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class FirstRealizationInterfaceTest {
    @Test
    public void FirstRealizationInterfaceTest1(){
        FirstRealizationInterface firstRealizationInterface = new
                FirstRealizationInterface(0,5,1,2);

    }
    @Test(expected = IllegalArgumentException.class)
    public void FirstRealizationInterfaceTestWrong(){
        FirstRealizationInterface firstRealizationInterface = new
                FirstRealizationInterface(6,5,1,2);
    }
    @Test
    public void calculateXTest(){
        FirstRealizationInterface firstRealizationInterface = new
                FirstRealizationInterface(0,5,1,2);
        double res = firstRealizationInterface.calculateX(2);
        assertEquals(4,res,0.01);
    }
    @Test(expected = IllegalArgumentException.class)
    public void calculateXTestWrong1(){
        FirstRealizationInterface firstRealizationInterface = new
                FirstRealizationInterface(0,5,1,2);
        double res = firstRealizationInterface.calculateX(-1);
    }
    @Test(expected = IllegalArgumentException.class)
    public void calculateXTestWrong2(){
        FirstRealizationInterface firstRealizationInterface = new
                FirstRealizationInterface(0,5,1,2);
        double res = firstRealizationInterface.calculateX(6);
    }
    @Test
    public void getATest(){
        FirstRealizationInterface firstRealizationInterface = new
                FirstRealizationInterface(0,5,1,2);
        double a1 = firstRealizationInterface.getA();
        assertEquals(0,a1,0.01);
    }
    @Test
    public void getBTest(){
        FirstRealizationInterface firstRealizationInterface = new
                FirstRealizationInterface(0,5,1,2);
        double b1 = firstRealizationInterface.getB();
        assertEquals(5,b1,0.01);
    }

}