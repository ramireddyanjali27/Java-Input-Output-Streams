package InputOutputStreamExamples;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
class Student implements Serializable{
	int id;
	String name;
	double marks;
	Student(int id,String name,double marks){
		this.id=id;
		this.name=name;
		this.marks=marks;
	}
}
public class ObjectOutputStreamEx {

	public static void main(String[] args) {
		Student s=new Student(101,"anjali",90.9);
		// TODO Auto-generated method stub
/*try {
	FileOutputStream fos=new FileOutputStream("C:\\Users\\lenovo\\Desktop\\object.dat");
	ObjectOutputStream oos=new ObjectOutputStream(fos);
	oos.writeObject(s);
	oos.close();
	fos.close();
	System.out.println("Writing completed");
}catch(Exception e) {
	System.out.println(e);
}*/
		//ObjectInputStreamExample															
		try {
	
		FileInputStream fis=new FileInputStream("C:\\Users\\lenovo\\Desktop\\object.dat");
		ObjectInputStream ois=new ObjectInputStream(fis);
		Student s1=(Student) ois.readObject();
		System.out.println("Id:"+s1.id);
		System.out.println("Name:"+s1.name);
		System.out.println("Marks:"+s1.marks);
	}catch(Exception e) {
		System.out.println(e);
	  }
	}
  }
