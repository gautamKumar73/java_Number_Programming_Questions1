import java.util.Scanner;
class factor
{
	static Scanner sc=new Scanner(System.in);
	public static void main(String [] args)
		{
			System.out.print("Enter the value: ");
			int number=sc.nextInt();
			printFactor(number);
		}
		public static void printFactor(int n){
			for(int i=1; i<=n/2; i++){
				if(n%i==0){
					System.out.println(i +" ");
				}
			}
		}
}
