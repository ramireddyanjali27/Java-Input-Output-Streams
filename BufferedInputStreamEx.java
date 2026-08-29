package InputOutputStreamExamples;

import java.io.BufferedInputStream;
import java.io.FileInputStream;

public class BufferedInputStreamEx {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			FileInputStream fis=new FileInputStream("C:\\Users\\lenovo\\Desktop\\Anjali.txt");
			BufferedInputStream bis=new BufferedInputStream(fis);
			int data;
			while((data=bis.read())!=-1) {
				System.out.print((char)data);
			}
			bis.close();
			fis.close();
		}catch(Exception e) {
			System.out.println(e);
		}

	}

}