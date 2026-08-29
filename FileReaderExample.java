package InputOutputStreamExamples;

import java.io.FileReader;

public class FileReaderExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         try {
	         FileReader fr=new FileReader("C:\\Users\\lenovo\\Desktop\\Anjali.txt");
	         int data;
	         while((data=fr.read())!=-1) {
		     System.out.print((char)(data));
	       }
	         fr.close();
         }catch(Exception e) {
	       System.out.println(e);
         }
	  }
    }
