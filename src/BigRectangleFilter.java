import java.awt.*;

public class BigRectangleFilter implements Filter
{
    //    Provide a class BigRectangleFilter
    //    which implements the Filter interface
    //    whose accept method accepts all java Rectangle objects that have a perimeter > 10.
    //    Rectangle is an existing java class, so use it do not create your own!
    @Override
    public boolean accept(Object x)
    {
        Rectangle rect = (Rectangle) x;
        if (rect.height * 2 + rect.width * 2 > 10) {
            return (true);
        } else {
            return (false);
        }
    }
}
