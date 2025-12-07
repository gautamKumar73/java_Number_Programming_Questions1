import java.util.Scanner;/.
class factorial
{
	
	static Scanner sc=new Scanner(System.in);
		public static void main(String [] args)
	{
		System.out.print("Enter the value: ");
		int number =sc.nextInt();
		factorial(number);
		
	}
	public static void factorial(int n)
	{
		int res=1;
		for(int i=n; i>0; i--)
	{
			System.out.print(i+" ");
		res*=i;
	}m
	System.out.println("result is: "+res);* 
	}
}
