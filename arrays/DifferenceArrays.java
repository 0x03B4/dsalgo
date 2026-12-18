public class DifferenceArrays
{
    public static int[] differenceArray(int[] array)
    {
        if (array == null)
        {
            return null;
        }

        if (array.length == 0)
        {
            return new int[]{0};
        }

        int[] differences = new int[array.length + 1];

        differences[0] = array[0];

        for (int i = 1; i < array.length; i++)
        {
            differences[i] = array[i] - array[i - 1];
        }

        differences[array.length] = 0;

        return differences;
    }

    public static void add(int start, int end, int value, int[] differences)
    {
        if (differences == null || start > end || start < 0 || end >= differences.length - 1 || differences.length == 0)
        {
            return;
        }

        differences[start] += value;
        differences[end + 1] -= value;
    }

    public static int[] constructArray(int[] differences)
    {
        if (differences == null || differences.length == 0)
        {
            return differences;
        }

        if (differences.length == 1)
        {
            return new int[0];
        }

        int[] array = new int[differences.length - 1];
        
        array[0] = differences[0];

        for (int i = 1; i < differences.length - 1; i++)
        {
            array[i] = array[i - 1] + differences[i];
        }

        return array;
    }
}
