import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ByteStream  {
	public static void main(String[] args)throws IOException {
		//https://www.geeksforgeeks.org/character-stream-vs-byte-stream-java/?ref=rp
		FileInputStream fis=null;// to read the data
		FileOutputStream fout=null;// to write the data
		
		try {
			fis= new FileInputStream("/Users/sathi/Downloads/sample.rtf");
			fout=new FileOutputStream("/Users/sathi/Downloads/samplecopy.rtf");
			int temp;
			while((temp=fis.read())!=-1) {
				fout.write((byte)temp);
			}
				System.out.println("program executed successfully");
			
			
		}
		finally {
			if(fis!=null)
			{
				fis.close();
			}
			if(fout!=null)
			{
				fout.close();
			}
		}
		
		
		
	}

}
