import java.util.*;
class  armStrongNumber
{
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) 
	{
		System.out.print("Enter the value: ");
		int n=sc.nextInt();
		if(isArmstrong(n))
			System.out.println("it is a armstrong number");
		else
			System.out.println("it is not a armstrong number");
	}
	
	public static boolean isArmstrong(int n)
	{
		int lastDigit=0;
		int sum=0;
		int temp=n;
		while(n>0)
		{
			lastDigit=n%10;
			sum+=lastDigit*lastDigit*lastDigit;
			n=n/10;
		}
		return temp==sum;
	}
}
