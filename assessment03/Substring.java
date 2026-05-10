package assessment03;

import java.util.Scanner;

public class Substring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		if(str.length()>=2) {
			System.out.println(str.substring(0,2));
		}
		else if(str.length()==1) {
			System.out.println(str+"@");
		}
		else {
			System.out.println("@@");
		}
		
	}

}
