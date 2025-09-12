import java.awt.Rectangle;
import java.util.ArrayList;

public class BigRectLister
{
    public static void main(String[] args)
    {
        //    Then write a program BigRectLister.java
        //    that creates an ArrayList of 10 Rectangles
        //    making sure that you have several that are under and several that are over a perimeter of 10.
        //    List the rectangles that have big perimeters.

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
