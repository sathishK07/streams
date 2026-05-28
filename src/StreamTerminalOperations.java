import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamTerminalOperations {
	public static void main(String[] args) {
		//https://www.geeksforgeeks.org/stream-in-java/
		List<Integer> numbers=Arrays.asList(2,3,4,5);
		Set<Integer> square=numbers.stream().map(x->x*x).collect(Collectors.toSet());
		System.out.println(square);
		//for each
		numbers.stream().map(x->x*x).forEach(y->System.out.println(y));
		
		//reduce
		//numbers.stream().filter(x->x%2==0).forEach(y->System.out.println(y));
		int even=numbers.stream().filter(x->x%2==0).reduce(0, (ans,i)->ans+i);//ans=0,i=2,4
		System.out.println(even);
		
	}

}
