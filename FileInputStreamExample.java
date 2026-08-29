package InputOutputStreamExamples;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
public class FileInputStreamExample {

	public static void main(String[] args) throws FileNotFoundException{
		// TODO Auto-generated method stub
FileInputStream fis=new FileInputStream("C:\\Users\\lenovo\\Desktop\\Anjali.txt");
int ch;
try {
	while((ch=fis.read())!=-1) {
		System.out.print((char)(ch));
	}
}catch(Exception e) {
	System.out.println(e);
}
	}

}
