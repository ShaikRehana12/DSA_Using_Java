/* Generate the Fibonacci Series
Given a number n, print the first n terms of the Fibonacci series. Begin with 0 and 1, and
generate each next value by adding the previous two values. */
import java.util.*;
class FibonacciGenerator
{
    public void printSeries(int n)
    {
        if(n <= 0)
        {
            System.out.println("Please enter a positive integer.");
            return;
        }
        long first = 0;
        long second = 1;
        for(int i = 1; i <= n ; i++)
        {
            System.out.print(first+ " ");
            long next = first + second;
            first = second;
            second = next;
        }
        System.out.println();
    }
}
public class Fibonacci
{
    public static void main(String ar[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of terms :");

        if(sc.hasNextInt())
        {
                int n = sc.nextInt();
            FibonacciGenerator fg = new FibonacciGenerator();
            fg.printSeries(n);
        }
        else
        {
            System.out.println("Please enter a valid integer.");
        }
    }
}