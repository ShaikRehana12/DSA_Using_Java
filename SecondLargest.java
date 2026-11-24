class solutions
{
    public static int findSecond(int[] arr)
    {
        if(arr == null && arr.length < 2)
        {
            return -1;
        }
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for(int num : arr)
        {
            if(num > largest)
            {
                secondLargest = largest;
                largest = num;
            }
            else if(num > secondLargest && num != largest)
            {
                secondLargest = num;
            }
        }
        return secondLargest == Integer.MIN_VALUE ? - 1: secondLargest;
    }
}
class SecondLargest
{
    public static void main(String ar[])
    {
        solutions s = new solutions();
        int result = s.findSecond(new int[] {10,25,36,50});
        System.out.println(result);
    }
}