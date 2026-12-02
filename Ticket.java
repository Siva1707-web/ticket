import java.io.*;
import java.util.*;

class Ticket {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.print("Enter your age : ");
		int age = s.nextInt();
		int price = 200;

		if(age >= 60 ){
			System.out.println("Discount Amount : " + (price/100) * 40);
			System.out.println("Payable Amount : " + (price/100) * 60);
		} 
		else if(age < 60 && age >= 18) {
			System.out.println("Discount Amount : 0");
			System.out.println("Payable Amount : " + price);
		}
		else if(age < 18 && age >=13) {
			System.out.println("Discount Amount : " + (price/100) * 25);
			System.out.println("Payable Amount : " + (price/100) * 75);	
		}
		else if(age < 13 && age >= 5) {
			System.out.println("Discount Amount : " + (price/100) * 50);
			System.out.println("Payable Amount : " + (price/100) * 50);
		}
		else {
			System.out.println("Ticket is free for you.");
		}
	}
}