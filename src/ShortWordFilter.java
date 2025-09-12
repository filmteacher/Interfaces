public class ShortWordFilter implements Filter
{
    @Override
    public boolean accept(Object x)
    {
        //    Provide a class ShortWordFilter
        //    which implements the Filter interface
        //    whose accept method accepts all strings of length < 5.
        String word = (String) x;
            return word.length() < 5;
    }
}
