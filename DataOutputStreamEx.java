package InputOutputStreamExamples;

import java.io.DataOutputStream;
import java.io.FileOutputStream;

public class DataOutputStreamEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
try {
	FileOutputStream fos=new FileOutputStream("C:\\Users\\lenovo\\Desktop\\Sample.txt");
	DataOutputStream dos=new DataOutputStream(fos);
	dos.writeInt(678);
	dos.writeUTF("Anjali");
	dos.writeDouble(89.45);
	dos.writeBoolean(true);
	System.out.println("Writing completed");
	dos.close();
	fos.close();
}catch(Exception e) {
	System.out.println(e);
}
	}

}
