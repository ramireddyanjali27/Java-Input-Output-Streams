package InputOutputStreamExamples;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ReadingDataExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
       BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
       int a=Integer.parseInt(br.readLine());
       String name=br.readLine();
       System.out.println(a);
       System.out.println(name);
	}catch(Exception e) {
		System.out.println(e);
	}

}
}