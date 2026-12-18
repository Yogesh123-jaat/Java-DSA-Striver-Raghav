package Arrays;

public class FindSecondLargestInBetter 
{
	public static void main(String[] args) 
	{
		int[] arr = {12,-8,45,114,-74,85,65,20,36,48,-41};
		int max = Integer.MIN_VALUE;
		int smax = Integer.MIN_VALUE;
		
		for(int i = 0; i < arr.length; i++)
		{
			if(arr[i] > max)
			{
				max = arr[i];
			}
		}
		
		for(int i = 0; i < arr.length; i++)
		{
			if(arr[i] > smax && arr[i] != max) smax = arr[i];
		}
		
		System.out.println("Max : " + max);
		System.out.println("Second max : " + smax);
	}
}
