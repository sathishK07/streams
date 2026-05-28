import java.util.Arrays;
import java.util.List;

public class StreamReduce {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List <Integer> nums=Arrays.asList(2,3,4,5,6);
		int a=nums.stream().filter(num->num%2==0).reduce(0,(ans,i)->ans+i);
		System.out.println("the sum="+a);

	}

}
