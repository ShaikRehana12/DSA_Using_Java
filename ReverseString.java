class solutions
{
    public void reverse(char[] s)
    {
        int left = 0;
        int right = s.length - 1;
        while(left < right)
        {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            left++;
            right--;
        }
    }
}
public class ReverseString
{
	public static void main(String[] args) {
		solutions s = new solutions();
		char[] result = "rehana".toCharArray();
		s.reverse(result);
		System.out.println(result);
	}
}