package InputOutputStreamExamples;

import java.io.BufferedOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileOutputStream;
public class BufferedOutputStreamEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
FileOutputStream fos=new FileOutputStream("C:\\Users\\lenovo\\Desktop\\Sample.txt");
BufferedOutputStream bos=new BufferedOutputStream(fos);
String msg="in that students are very very good";
bos.flush();
System.out.println("Writing completes successfully");
bos.close();
fos.close();
	}catch(Exception e) {
		System.out.println(e);
	}

}
}
