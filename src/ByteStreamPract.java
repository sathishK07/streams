import java.io.*;
public class ByteStreamPract  {
	//https://www.geeksforgeeks.org/character-stream-vs-byte-stream-java/
	public static void main(String[] args) throws IOException {
		FileInputStream fin=null;
		FileOutputStream fos=null;
		try {
			fin =new FileInputStream("/Users/sathi/Downloads/sample.txt");
			fos= new FileOutputStream("/Users/sathi/Downloads/sample2.txt");
			int temp;
			while((temp=fin.read())!=-1) {
				fos.write((temp));
				
				
			}
			
			System.out.println("success");
			
		}
		catch(Exception e) {
			System.out.println(e);
		}
		finally {
			fos.flush();
			fos.close();
			fin.close();
		}
	}

}
