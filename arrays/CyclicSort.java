public class CyclicSort
{
    public static int[] sort(int[] numbers, int rangeStart)
    {
        if (rangeStart != 0 && rangeStart != 1)
        {
            throw new IllegalArgumentException("The start of the integer range should be 0 or 1.");
        }

        if (numbers == null || numbers.length == 0)
        {
            return numbers;
        }

        int i = 0;

        while (i < numbers.length)
        {

            int correctIndex = rangeStart == 0 ? numbers[i] : numbers[i] - 1;

            if (correctIndex < 0 || correctIndex >= numbers.length)
            {
                throw new IllegalArgumentException("The array should contain contiguos integers within the range [0, n - 1] or [1, n].");
            }

            int temp = numbers[correctIndex];

            if (i != correctIndex)
            {
                if (numbers[i] == numbers[correctIndex])
                {
                    throw new IllegalArgumentException("The array should not contain duplicates.");
                }

                numbers[correctIndex] = numbers[i];
                numbers[i] = temp;
            }
            
            else
            {
                i++;
            }
        }

        return numbers;
    }

}
