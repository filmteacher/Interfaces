public class ShortWordFilter implements Filter
{
    //    Provide a class ShortWordFilter
    //    which implements the Filter interface
    //    whose accept method accepts all strings of length < 5.
    @Override
    public boolean accept(Object x) {
        String word = (String) x;
        if (word.length() < 5)
        {
            return (true);
        }
        else
        {
            return (false);
        }
    }
}
