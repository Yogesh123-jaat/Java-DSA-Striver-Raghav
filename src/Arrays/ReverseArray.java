package Arrays;

import java.util.Arrays;

public class ReverseArray 
{
	public static void main(String[] args) 
	{
		int[] arr = {12,-8,45,114,-74,85,65,20,36,48,-41};
		
		int i = 0;
		int j = arr.length - 1;
		
		while(i < j)  // i != j
		{
			int temp = arr[i];
			arr[i] = arr[j];
			arr[j] = temp;
			
			i++;
			j--;
		}
		
		System.out.println(Arrays.toString(arr));
	}
}
