package InputOutputStreamExamples;

import java.io.DataInputStream;
import java.io.FileInputStream;

public class DataInputStreamEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      try {
    	  FileInputStream fis=new FileInputStream("C:\\Users\\lenovo\\Desktop\\Sample.txt");
	      DataInputStream dis=new DataInputStream(fis);
	      int a=dis.readInt();
	      double d=dis.readDouble();
	      String name=dis.readUTF();
	      boolean f=dis.readBoolean();
	      System.out.println("Int:"+a);
	      System.out.println("Double:"+d);
	      System.out.println("String:"+name);
	      System.out.println("Boolean"+f);
      }catch(Exception e) {
	      System.out.println(e);
         }
	  }
   }
