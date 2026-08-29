package InputOutputStreamExamples;

import java.io.FileWriter;

public class FileWriterExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
          FileWriter fw=new FileWriter("C:\\Users\\lenovo\\Desktop\\Anjali1.txt");
          String s="svpcet college";
          fw.write(s);
          fw.close();
          System.out.println("Writing completed");
	   }catch(Exception e) {
		System.out.println(e);
	    }
	}
}
