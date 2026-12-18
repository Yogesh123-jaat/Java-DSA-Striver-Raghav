package Arrays;

public class TwoSumBruteForce 
{
	public static void main(String[] args) 
	{
		int[] arr = {12,1,5,7,-4,3,2,10};
		int target = 85;
		System.out.println(found(arr , target));
		
	}
	
	public static boolean found(int[] arr , int target)
	{
		for(int i = 0; i < arr.length; i++)
		{
			for(int j = i+1; j < arr.length; j++)
			{
				if((arr[i] + arr[j]) == target) 
				{
					return true;
				}
			}
		}
		
		return false;
	}
}
