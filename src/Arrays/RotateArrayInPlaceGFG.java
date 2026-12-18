package Arrays;

import java.util.Arrays;

public class RotateArrayInPlaceGFG 
{
	public static void main(String[] args) 
	{
		int[] arr = {12,-8,45,114,-74,85,65,20,36,48,-41};
		int d = 5;
		
		int n = arr.length;
        d = d%n;
        reverse(arr , 0 , d-1);
        reverse(arr , d , n-1);
        reverse(arr , 0 , n-1);
        
        System.out.println(Arrays.toString(arr));
	}
	
	public static void reverse(int[] arr , int i , int j)
    {
        while(i < j)
        {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            
            i++;
            j--;
        }
    }
}
