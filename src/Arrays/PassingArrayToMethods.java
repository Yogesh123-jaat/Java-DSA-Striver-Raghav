package Arrays;

public class PassingArrayToMethods 
{
	public static void main(String[] args) 
	{
		int[] x = {4,8,74,56,12,77,45};
		
		change(x);
		
		System.out.println(x[3]);
		
	}
	
	public static void change(int[] x)
	{
		x[3] = -1;
	}
}
