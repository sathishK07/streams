import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ByteInputStreamPract {
	public static void main(String[] args) throws FileNotFoundException  {
		FileInputStream fin=new FileInputStream("/Users/sathi/Downloads/sample.txt");
		BufferedInputStream bis=new BufferedInputStream(fin);
		
		//String s="working on byte stream";
		int temp;
		try {
			while((temp=bis.read())!=-1) {
				System.out.print((char)temp);
				
			}
			fin.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
