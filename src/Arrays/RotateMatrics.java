package Arrays;

import java.util.Arrays;

public class RotateMatrics 
{
	public static void main(String[] args) 
	{
		int[][] mat = {
				{1,2,3},
				{4,5,6},
				{7,8,9}
		};
		
		rotate(mat);
		
		for(int[] arr : mat)
		{
			System.out.println(Arrays.toString(arr));
		}
	}
	
	public static void rotate(int[][] mat)
	{
		for(int i = 0; i < mat.length; i++)
		{
			for(int j = i; j < mat[i].length; j++)
			{
				swap(mat , i , j);
			}
		}
		
		for(int i = 0; i < mat.length; i++)
		{
			reverse(mat[i]);
		}
	}
	
	public static void reverse(int[] mat)
	{
		int left = 0;
		int right = mat.length - 1;
		
		while(left < right)
		{
			int temp = mat[left];
			mat[left] = mat[right];
			mat[right] = temp;
			
			left++;
			right--;
		}
	}
	public static void swap(int[][] mat , int i , int j)
	{
		int temp = mat[i][j];
		mat[i][j] = mat[j][i];
		mat[j][i] = temp;
	}
}
