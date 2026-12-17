public class PrefixSums
{
    public static int[] sumArray(int[] array)
    {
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
        return sums[end + 1] - sums[start];
    }
}
