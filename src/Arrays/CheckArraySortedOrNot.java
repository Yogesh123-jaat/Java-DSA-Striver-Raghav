package Arrays;

public class CheckArraySortedOrNot 
{
	public static void main(String[] args) 
	{
		int[] arr = {-52,-7,6,10,11,12,14,36,74,85,4};
		
		System.out.println(check(arr));
		
	}
	
	public static boolean check(int[] arr)
	{
		for(int i = 0; i < arr.length - 1; i++)
		{
			if(arr[i] > arr[i+1]) return false;
		}
		return true;
	}
}
