import java.awt.Rectangle;
import java.util.ArrayList;

/**
 * @author bennetrd
 */

public class BigRectLister
{
    /**
     * This program creates an ArrayList of 10 Rectangles,
     * passing each Rectangle to a BigRectangleFilter,
     * which prints those that have a perimeter > 10.
     * @param args
     */

    public static void main(String[] args)
    {


        ArrayList<Rectangle> rectList = new ArrayList<>();

        rectList.add(new Rectangle(10, 20));
        rectList.add(new Rectangle(15, 2));
        rectList.add(new Rectangle(1, 1));
        rectList.add(new Rectangle(1, 3));
        rectList.add(new Rectangle(10, 1));
        rectList.add(new Rectangle(2, 2));
        rectList.add(new Rectangle(100, 100));
        rectList.add(new Rectangle(1, 4));
        rectList.add(new Rectangle(5, 1));
        rectList.add(new Rectangle(100, 300));

        for (int i = 0; i < 10; i++) {
            BigRectangleFilter bigrectfilter = new BigRectangleFilter();

            if (bigrectfilter.accept(rectList.get(i))) {
                System.out.println(rectList.get(i));
            }
        }
    }
}
