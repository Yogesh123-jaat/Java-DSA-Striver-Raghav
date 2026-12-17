package Arrays;

public class LinearSearch 
{
	public static void main(String[] args) 
	{
		int[] arr = {14,15,12,78,52,65,41,23,58};
		int x = 41;
		boolean flag = false;
		
		for(int i = 0; i < arr.length; i++)
		{
			if(arr[i] == x)
			{
				flag = true;
			}
		}
		
		if(flag)
		{
			System.out.println("Element present in array : " + x);
		}
		else
		{
			System.out.println("Element doesn't present in array...");
		}
	}
}
