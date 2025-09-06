//imports (ie import java.util.Scanner)

/**
 * This program will show imprecisions when using large numbers.
 * @author Daniela Kolacheva, dkolacheva@student.sdccd.edu
 * @version v1.0
 * @since 9/6/2025
 */
public class ImprecisionNumbers
{
    public static void main (String[] args){
        ////Variables
        //Initialize double var x to 12345.6789e200
        double x = 12345.6789e200;
        //create double vars for y and z
        double y, z;
        
        ////Operations
        y=1/x;
        z=x*y;
        
        ////Output
        //print out x
        System.out.println("The value of x is: " + x);
        //print out y
        System.out.println("The value of y is: " + y);
        //print out z (x*y)
        System.out.println("The value of z (x*y) is: " + (x*y));
        //print out (1-z)
        System.out.println("The value of 1-z is: " + (1-z));
    }
}