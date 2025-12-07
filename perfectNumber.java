	import java.util.Scanner;
	class perfectNumber
	{
	static Scanner sc=new Scanner(System.in);
		public static void main(String [] args){
			System.out.print("Enter the value: ");
			int number=sc.nextInt();
			boolean res=perfectNumber(number);
			if(res){
				System.out.println("it is perfect Number");
			}else{
				System.out.println("not perfect Number");
			}
		}
		public static boolean perfectNumber(int n)
		{
			int sum=0;
			for(int i=1; i<=n/2;i++)
			{
				if(n%i==0){
					sum+=i;
				}
			}
			return sum==n;
		}
	}