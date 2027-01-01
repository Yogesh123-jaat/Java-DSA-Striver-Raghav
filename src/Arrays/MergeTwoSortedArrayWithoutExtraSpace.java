package Arrays;

import java.util.Arrays;

public class MergeTwoSortedArrayWithoutExtraSpace 
{
	public static void main(String[] args) 
	{
		int[] a = {1,3,5,7};
		
		int[] b = {0,2,6,8,9};
		
		int[] c = new int[a.length + b.length];
		
//		mergeBrute(a,b,c);
//		mergeOptimal(a,b);   // TC : O(min(n,m)) + O(nlogn) + O(mlogm) SC: O(1)
		mergeOptimalTwo(a,b);  // TC : O(log2n+m) * O(n+m) SC : O(1)
		
		System.out.println(Arrays.toString(a));
		System.out.println(Arrays.toString(b));
	}
	
	public static void swapIfGreater(int[] a , int[] b , int idx1 , int idx2)
	{
		if(a[idx1] > b[idx2])
		{
			int temp = a[idx1];
			a[idx1] = b[idx2];
			b[idx2] = temp;
		}
	}
	
	public static void mergeOptimalTwo(int[] a , int[] b)
	{
		int len = (a.length + b.length);
		int gap = (len/2) + (len % 2);
		while(gap > 0)
		{
			int left = 0;
			int right = left + gap;
			
			while(right < len)
			{
				if(left < a.length && right >= a.length)
				{
					swapIfGreater(a , b , left , (right - a.length));
				}
				else if(left >= a.length)
				{
					swapIfGreater(b , b , (left - a.length) , (right - a.length));
				}
				else
				{
					swapIfGreater(a , a , left , right);
				}
				
				left++;
				right++;
			}
			
			if(gap == 1) break;
			gap = (gap/2) + (gap%2);
		}
	}
	
	public static void mergeOptimal(int[] a , int[] b)
	{
		int left = a.length - 1;
		int right = 0;
		
		while(left >= 0 && right < b.length)
		{
			if(a[left] > b[right])
			{
				int temp = a[left];
				a[left] = b[right];
				b[right] = temp;
				left--;
				right++;
			}
			else
			{
				break;
			}
		}
		
		Arrays.sort(a);
		Arrays.sort(b);
	}
	
	public static void mergeBrute(int[] a , int[] b , int[] c)
	{
		int i=0,j=0,k=0;
		
		while(i < a.length && j < b.length)
		{
			if(a[i] < b[j]) c[k++] = a[i++];
			else c[k++] = b[j++];
		}
		
		while(i < a.length)
		{
			c[k++] = a[i++];
		}
		
		while(j < b.length)
		{
			c[k++] = b[j++];
		}
		
		for(i = 0; i < (a.length + b.length); i++)
		{
			if(i < a.length) a[i] = c[i];
			else b[i-a.length] = c[i];
		}
	}
}
