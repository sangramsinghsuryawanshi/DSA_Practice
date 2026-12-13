package dsa.array;

public class RemoveTheDuplicates
{
	public static void main(String []ar)
	{
		int[] n = {0, 0, 1, 1, 2, 2, 3};
		System.out.println("Count: "+uniqueEleCount(n));
		
	}
	public static int uniqueEleCount(int[] n)
	{
		if(n.length == 0)
		{
			return 0;
		}

		int k = 0;
		for(int i = 1; i<n.length;i++)
		{
			if(n[k]!=n[i])
			{
				k++;
				n[k] = n[i];
			}
		}
		return k+1;

	}
}