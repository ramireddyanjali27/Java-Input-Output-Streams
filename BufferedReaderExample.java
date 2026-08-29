package InputOutputStreamExamples;

import java.io.BufferedReader;
import java.io.FileReader;

public class BufferedReaderExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			FileReader fr=new FileReader("C:\\Users\\lenovo\\Desktop\\Example.txt");
		
            BufferedReader br=new BufferedReader(fr);
            int data;
            while((data=br.read())!=-1) {
	        System.out.print((char)data);
            }
            br.close();
            fr.close();
	   }catch(Exception e) {
		System.out.println(e);
	     }
	   }
    }
