public class PrefixSums
{
    public static int[] sumArray(int[] array)
    {
        if (array == null || array.length == 0)
        {
            return array;
        }

        int[] sums = new int[array.length + 1];

        sums[0] = 0;

        for (int i = 1; i <= array.length; i++)
        {
            sums[i] = sums[i - 1] + array[i - 1];
        }

        return sums;
    }

    public static int sum(int start, int end, int[] sums)
    {
        if (sums == null || sums.length == 0)
        {
            return 0;
        }

        if (start > end || start < 0 || end >= sums.length - 1)
        {
            return 0;
        }


        return sums[end + 1] - sums[start];
    }
}
