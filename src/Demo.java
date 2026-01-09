import java.util.Scanner;

public class Demo {

	public static void main(String[] args) {
		int n;
		System.out.println("Enter the number: ");
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		if(n%2==0) {
			System.out.println(n+ " is an even number");
		}
		else {
			System.out.println(n+ " is a odd number");
		}
		// TODO Auto-generated method stub

	}

}
