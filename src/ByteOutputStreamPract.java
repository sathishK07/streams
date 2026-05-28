import java.io.*;
public class ByteOutputStreamPract {

	public static void main(String[] args)throws FileNotFoundException {
		// TODO Auto-generated method stub
		FileOutputStream fos=new FileOutputStream("/Users/sathi/Downloads/sample1.txt");
		BufferedOutputStream bos=new BufferedOutputStream(fos);
		String s="welcome to core java and stream concepts";
		byte[] b=s.getBytes();
		try{
			bos.write(b);
			System.out.println("written successfully");
			bos.flush();
			bos.close();
			fos.close();
		}
		catch(Exception e) {
			System.out.println(e);
		}
		

	}

}
