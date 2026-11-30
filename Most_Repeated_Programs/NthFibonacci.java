/*2. Find the nth Fibonacci Number
Given a position n, return the Fibonacci number at that position. Use an iterative approach and
handle the starting positions correctly. */
import java.util.*;
class NthFibonacciGenerator
{
    public long findNthFibonacci(int n)
    {
        if(n < 0)
        {
            System.out.println("Please enter a non-negative integer.");
            return -1;
        }
        else if(n == 0)
        {
            return 0;
        }
        else if(n == 1)
        {
            return 1;
        }

        long first = 0;
        long second = 1;
        long nthFibonacci = 0;

        for(int i = 2; i <= n; i++)
        {
            nthFibonacci = first + second;
            first = second;
            second = nthFibonacci;
        }

        return nthFibonacci;
    }
}
public class NthFibonacci
{
    public static void main(String ar[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the position n to find the nth Fibonacci number :");

        if(sc.hasNextInt())
        {
            int n = sc.nextInt();
            NthFibonacciGenerator nfg = new NthFibonacciGenerator();
            long result = nfg.findNthFibonacci(n);
            if(result != -1)
            {
                System.out.println("The " + n + "th Fibonacci number is: " + result);
            }
        }
        else
        {
            System.out.println("Please enter a valid integer.");
        }
    }
}