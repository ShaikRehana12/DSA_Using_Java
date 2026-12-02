class Prime 
{
    public boolean isprime(int n)
    {
        if(n < 2)
        {
           return false;
        }
        for(int i = 2; i <= n / i; i++)
        {
            if(n % i == 0)   
            {
                return false;
            }
        }
        return true;
    }
}
public class PrimeNumber{
    public static void main(String ar[])
    {
        Prime p = new Prime();
        System.out.println(p.isprime(17));
        System.out.println(p.isprime(6));
    }
}