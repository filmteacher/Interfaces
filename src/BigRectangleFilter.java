import java.awt.*;

/**
 * This class implements the Filter interface and has a single method.
 * @author bennetrd
 */

public class BigRectangleFilter implements Filter
{
    /**
     * This method returns true if the perimeter of the Rectangle is greater than 10.
     * @param x
     * @return
     */
    @Override
    public boolean accept(Object x)
    {
        Rectangle rect = (Rectangle) x;
        return (rect.height * 2 + rect.width * 2 > 10);
    }
}
