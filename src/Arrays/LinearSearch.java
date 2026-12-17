package Arrays;

public class LinearSearch 
{
	public static void main(String[] args) 
	{
		int[] arr = {14,15,12,78,52,65,41,23,58};
		int x = 41;
		boolean flag = false;
		int idx = -1;
		
		for(int i = 0; i < arr.length; i++)
		{
			if(arr[i] == x)
			{
				flag = true;
				idx = i;
				break;
			}
		}
		
		if(flag)
		{
			System.out.println("Element present in array : " + x + " At the index : " + idx);
		}
		else
		{
			System.out.println("Element doesn't present in array...");
		}
	}
}
