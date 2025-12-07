import java.util.Scanner;
class addOrEven
{
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) 
	{
		System.out.print("Enter a values :");
		int value=sc.nextInt();
		String res=(value%2==0)?"Even":"Odd";
		System.out.println("your answer is: "+res);
	}
}
