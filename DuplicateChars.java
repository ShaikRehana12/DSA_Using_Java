class solutions
{
    public void findDuplicates(char[] s)
    {
        int[] freq = new int[256];


        for (int i = 0; i < s.length; i++)
        {
            freq[s[i]]++;
        }


        for (int i = 0; i < s.length; i++)
        {
            if (freq[s[i]] > 1)
            {
                System.out.println(s[i]);
                System.out.println(s[i] + " - " + freq[s[i]] + " times");
                freq[s[i]] = 0;
            }
        }
    }
}

public class DuplicateChars
{
    public static void main(String[] args) {
        solutions s = new solutions();
        char[] input = "programming".toCharArray();
        s.findDuplicates(input);
    }
}