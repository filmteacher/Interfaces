public class ShortWordFilter implements Filter

/**
 * This class implements the Filter interface and has a single method.
 * @author bennetrd
 */

{
    /**
     * This method returns true if the length of the word is less than 5 characters..
     * @param x
     * @return
     */
    @Override
    public boolean accept(Object x)
    {
        String word = (String) x;
            return word.length() < 5;
    }
}
