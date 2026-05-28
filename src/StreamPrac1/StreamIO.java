package StreamPrac1;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class StreamIO {
	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("F://java/file.txt");
		FileOutputStream fos=new FileOutputStream("F://java/filecopy.txt");
		int temp;
		try {
			while((temp=fis.read())!=-1) {
				//System.out.println((byte)temp);
				fos.write(temp);
				
				
			}
			System.out.println("program executed successfully");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		finally {
			if(fis!=null)
				fis.close();
			if(fos!=null) {
				fos.close();
			}
			
		}
	}

}
