package week4module;
import java.util.*;
public class PowerCalculation {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the number:");
		 long a=sc.nextLong();
		 System.out.print("Enter the Power:");
		 long b=sc.nextLong();
		 long result=1;
		 for(long i=1;i<=b;i++) {
			 result*=a;
		 }
		 System.out.println("The result is:"+ result);
		 
	}

}
