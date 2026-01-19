package InputInJava;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Scanner;
import java.io.BufferedReader;

public class Demo {

	public static void main(String[] args) throws IOException {
		System.out.println("Enter the name");
//		int num=  System.in.read();
//		System.out.println(num-48); give the Asicc value 
//		InputStreamReader in = new InputStreamReader(System.in);
//		BufferedReader bf = new  BufferedReader(in);
		
	
//		
//		int num = Integer.parseInt(bf.readLine());
//		System.out.println(num);
//		
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		
//		bf.close();//close the resources
		
	}

}
