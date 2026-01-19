package HelloDemo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TryWithResour {

	public static void main(String[] args) throws NumberFormatException, IOException {
//		int i =0;
//		int j=0;
//		
//		try {
//			j=19/i;
//			System.out.println("Bye");
//		}
//		catch(Exception e) {
//			System.out.println("Soething went wrong ");
//		}
//		finally
//		{
//			System.out.println("Bye");
//		}
//
//	}
		
		int num =0;
		BufferedReader br = null;
		try {
			InputStreamReader in = new InputStreamReader(System.in);
			br = new BufferedReader(in);
			
			num = Integer.parseInt(br.readLine());
			System.out.println(num);
		}finally {
			br.close();
		}
	}

}
